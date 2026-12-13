package com.example.rockpaperscissors

import android.content.Intent
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import com.example.rockpaperscissors.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    // Backing property для ViewBinding: _binding живёт только между onCreate и onDestroy
    private var _binding: ActivityMainBinding? = null
    private val binding: ActivityMainBinding
        get() = _binding!!

    private var wins = 0
    private var draws = 0
    private var losses = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        restoreState(savedInstanceState)
        setupListeners()
        renderScore()
        if (wins + draws + losses > 0) binding.btnReset.isVisible = true
    }

    private fun setupListeners() = with(binding) {
        btnRock.setOnClickListener { playRound(Move.ROCK) }
        btnScissors.setOnClickListener { playRound(Move.SCISSORS) }
        btnPaper.setOnClickListener { playRound(Move.PAPER) }
        btnReset.setOnClickListener { resetGame() }

        // Явный Intent -> экран автора
        btnAuthor.setOnClickListener {
            startActivity(Intent(this@MainActivity, AuthorActivity::class.java))
        }
    }

    /** Один раунд: компьютер выбирает случайный ход, показываем обе иконки и красим панель. */
    private fun playRound(playerMove: Move) {
        val computerMove = Move.entries.random()
        val outcome = Outcome.of(playerMove, computerMove)

        when (outcome) {
            Outcome.WIN -> wins++
            Outcome.DRAW -> draws++
            Outcome.LOSE -> losses++
        }

        with(binding) {
            ivPlayer.setImageResource(playerMove.icon)
            ivComputer.setImageResource(computerMove.icon)

            tvHint.isVisible = false
            btnReset.isVisible = true

            tvResult.setText(outcome.text)
            paintBottomPanel(ContextCompat.getColor(this@MainActivity, outcome.color))
        }
        renderScore()
    }

    private fun resetGame() {
        wins = 0
        draws = 0
        losses = 0

        with(binding) {
            ivPlayer.setImageResource(R.drawable.ic_question)
            ivComputer.setImageResource(R.drawable.ic_question)
            tvHint.isVisible = true
            btnReset.isVisible = false
            tvResult.setText(R.string.result_start)
            paintBottomPanel(ContextCompat.getColor(this@MainActivity, R.color.result_neutral))
        }
        renderScore()
    }

    /** Меняем цвет фона-ShapeDrawable нижней панели, не трогая скругления. */
    private fun paintBottomPanel(color: Int) {
        (binding.bottomPanel.background.mutate() as GradientDrawable).setColor(color)
    }

    private fun renderScore() {
        binding.tvScore.text = getString(R.string.score_format, wins, draws, losses)
    }

    // --- сохранение счёта при пересоздании активности ---
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putIntArray(KEY_SCORE, intArrayOf(wins, draws, losses))
    }

    private fun restoreState(state: Bundle?) {
        state?.getIntArray(KEY_SCORE)?.let {
            wins = it[0]; draws = it[1]; losses = it[2]
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

    private companion object {
        const val KEY_SCORE = "score"
    }
}
