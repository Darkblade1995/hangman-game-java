🎮 Hangman Game (Java)
📌 Overview

This project is a console-based Hangman game written in Java.
The player must guess a secret word by entering letters or attempting to guess the full word. Each incorrect attempt reduces the number of available lives.

The project was created to practice core Java concepts, including collections, control flow, input validation, and basic game logic.

🎯 Features

Random word selection

Letter-by-letter or full-word guessing

Limited number of lives

Tracks previously used letters

Input validation with error handling

Console-based user interaction

🧠 Concepts Used

Java Collections (List, Set, HashSet)

Loops and conditional statements

Exception handling (try-catch)

Arrays and string manipulation

User input with Scanner

Basic game logic implementation

🛠️ Technologies

Language: Java

JDK: Java 8 or higher

Type: Console application

📂 Project Structure
hangman-game-java/
│
├── src/
│   └── hangman/
│       └── Hangman.java
│
└── README.md

▶️ How to Run

Clone the repository:

git clone https://github.com/your-username/hangman-game-java.git


Navigate to the project directory:

cd hangman-game-java


Compile the program:

javac src/hangman/Hangman.java


Run the game:

java -cp src hangman.Hangman

🧪 Game Rules

You start with 5 lives

You can enter:

A single letter, or

The entire word

Repeated letters do not reduce lives

Incorrect guesses reduce lives by one

The game ends when:

You guess the word correctly ✅

You run out of lives ❌

🚀 Learning Purpose

This project was built for learning and portfolio purposes, focusing on:

Improving Java fundamentals

Understanding how collections work

Applying clean logic to solve problems

Writing readable and maintainable code in English

📌 Possible Improvements

Add difficulty levels (easy / medium / hard)

Allow user-defined word lists

Add ASCII art for Hangman stages

Implement a replay option

Improve UI with colors or GUI (JavaFX / Swing)

👨‍💻 Author

Luis Fernando Agamez
Passionate about programming, problem-solving, and continuous learning.