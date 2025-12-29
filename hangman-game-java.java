package hangman;

import java.util.*;

public class Hangman {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random random = new Random();

        List<String> words = Arrays.asList("keyboard", "mouse", "screen", "program", "code", "python");
        String secret = words.get(random.nextInt(words.size())).toLowerCase();

        Set<Character> usedLetters = new HashSet<>();
        char[] progress = new char[secret.length()];
        Arrays.fill(progress, '_');

        int lives = 5;
        boolean won = false;

        System.out.println("Welcome to the Hangman game\n");
        System.out.println("Guess the word, you have " + lives + " lives");

        while (lives > 0 && !won) {

            System.out.println("\nWord: ");
            for (char c : progress) {
                System.out.print(c + " ");
            }

            System.out.println("");
            System.out.println("\nLives: " + lives + " | Used letters: " + usedLetters);
            System.out.println("Enter a letter or the full word: ");

            try {
                String attempt = input.nextLine().toLowerCase().trim();
                if (attempt.isEmpty()) throw new IllegalArgumentException("Empty input");

                // If the player tries to guess the whole word
                if (attempt.length() > 1) {
                    if (attempt.equals(secret)) {
                        won = true;
                        break;
                    } else {
                        System.out.println("Wrong word (-1 life)");
                        lives--;
                        continue;
                    }
                }

                // Guessing a single letter
                char letter = attempt.charAt(0);
                if (!Character.isLetter(letter)) {
                    throw new IllegalArgumentException("You must enter a letter!");
                }

                if (usedLetters.contains(letter)) {
                    System.out.println("You already tried the letter " + letter + ", no life lost");
                    continue;
                }

                usedLetters.add(letter);
                boolean correct = false;

                // Update progress
                for (int i = 0; i < secret.length(); i++) {
                    if (secret.charAt(i) == letter) {
                        progress[i] = letter;
                        correct = true;
                    }
                }

                if (correct) {
                    System.out.println("Good job! The letter " + letter + " is in the word");
                } else {
                    System.out.println("The letter " + letter + " is not in the word (-1 life)");
                    lives--;
                }

                won = new String(progress).equals(secret);

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        if (won) {
            System.out.println("\nYou won! The secret word was: " + secret +
                               ". You guessed it with " + lives + " lives left.");
        } else {
            System.out.println("\nNo lives left. The word was: " + secret);
        }
    }
}