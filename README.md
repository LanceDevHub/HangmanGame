# Hangman (Java)

A simple console-based implementation of the classic **Hangman** game written in Java. The project was created to practice object-oriented programming, loops, strings, and user interaction in the console.

## Features

* Randomly selects a word from a predefined list.
* Displays the current hangman stage using ASCII art.
* Reveals correctly guessed letters.
* Ends the game when the word is guessed or all lives are lost.

## Game Rules

* The player has **6 lives**.
* Each round, enter a single letter as your guess.
* If the guessed letter is part of the word, all matching positions are revealed.
* If the guessed letter is **not** part of the word, one life is lost.
* **Guessing a letter that has already been revealed also costs one life.**
* The game is won when all letters have been revealed.
* The game is lost when all 6 lives have been used.

## Project Structure

* **Main** – Starts the application.
* **HangmanGame** – Contains the game logic and controls the game flow.
* **WordGenerator** – Selects a random word from the predefined word list.
* **HangmanDrawer** – Displays the ASCII art for each hangman stage.

## Technologies

* Java
* Console application
* Object-oriented programming (OOP)
