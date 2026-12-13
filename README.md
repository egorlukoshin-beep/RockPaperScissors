# Камень, ножницы, бумага (Индивидуальный проект, тема №26)

Android Studio · Kotlin · ViewBinding · minSdk 24

## Как открыть
File → Open → выбрать папку RockPaperScissors → дождаться Gradle Sync → Run.

## Что заменить на свои данные
app/src/main/res/values/strings.xml, блок «Экран автора»:
author_student, author_group, author_supervisor (и author_project_theme при необходимости).

## Своя фотография
Положите фото в app/src/main/res/drawable/ (например photo.jpg) и в activity_author.xml
у ImageView @+id/ivAvatar замените android:src="@drawable/ic_avatar" на "@drawable/photo"
(и уберите android:padding, чтобы фото заполняло круг).

## Соответствие требованиям
| Требование | Где |
|---|---|
| ViewBinding + backing property | MainActivity, AuthorActivity (_binding / binding) |
| ConstraintLayout + LinearLayout | activity_main.xml, activity_author.xml |
| setOnClickListener, смена текста/цвета/isVisible | MainActivity |
| Собственные ShapeDrawable | res/drawable/bg_*.xml |
| Векторные иконки | res/drawable/ic_*.xml |
| Стили и строки | values/styles.xml, values/strings.xml |
| Тема / цвет StatusBar | values/themes.xml |
| Второй экран + явный Intent | AuthorActivity, кнопка ⓘ на главном экране |
| Регистрация в манифесте | AndroidManifest.xml |
| Экран автора: фото, текст, кнопка «Назад» (finish()) | activity_author.xml |
