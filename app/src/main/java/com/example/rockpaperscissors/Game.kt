package com.example.rockpaperscissors

import androidx.annotation.ColorRes
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

/** Вариант хода: иконка + название. */
enum class Move(@DrawableRes val icon: Int, @StringRes val title: Int) {
    ROCK(R.drawable.ic_rock, R.string.rock),
    SCISSORS(R.drawable.ic_scissors, R.string.scissors),
    PAPER(R.drawable.ic_paper, R.string.paper);

    /** Камень бьёт ножницы, ножницы бьют бумагу, бумага бьёт камень. */
    fun beats(other: Move): Boolean = when (this) {
        ROCK -> other == SCISSORS
        SCISSORS -> other == PAPER
        PAPER -> other == ROCK
    }
}

/** Результат раунда: цвет нижней панели + текст. */
enum class Outcome(@ColorRes val color: Int, @StringRes val text: Int) {
    WIN(R.color.result_win, R.string.result_win),
    LOSE(R.color.result_lose, R.string.result_lose),
    DRAW(R.color.result_draw, R.string.result_draw);

    companion object {
        fun of(player: Move, computer: Move): Outcome = when {
            player == computer -> DRAW
            player.beats(computer) -> WIN
            else -> LOSE
        }
    }
}
