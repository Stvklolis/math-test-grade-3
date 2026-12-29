# ΤΕΣΤ ΜΑΘΗΜΑΤΙΚΩΝ Γ΄ ΔΗΜΟΤΙΚΟΥ

Native Android application written in Kotlin and Jetpack Compose. The question bank is stored locally and the app works offline.

## Features
- Select one or more chapters and see the available question count.
- Student name is required before test creation.
- Randomized questions from selected chapters.
- Multiple-choice and free-answer questions.
- Score out of 100, correct and incorrect answers, explanations and revision chapters.
- Preview every generated test before the child starts.
- Print the test together with a separate answer and solution section in one A4 print job, or print either part separately.
- Custom mathematics launcher icon.

## Build
Requires JDK 17 and Android SDK 35.

```bash
gradle assembleDebug
```

Official textbook reference: https://old.ebooks.edu.gr/modules/ebook/show.php/DSDIM-C102/284/2026,6933/

Note: the included question bank is an initial locally stored practice set aligned with the textbook topics. It is not a verbatim reproduction of the textbook.
