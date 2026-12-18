package org.example;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class Quiz {
    private ArrayList<Flashcard> missedQuestions;
    private int score;
    public Quiz() {
        missedQuestions = new ArrayList<>();
        score = 0;
    }
    public void startQuiz(ArrayList<Flashcard> vocabulary, Scanner scanner) {
        if (vocabulary.size() < 4) {
            return;
        }
        ArrayList<Flashcard> questions = new ArrayList<>(vocabulary);
        Collections.shuffle(questions);

        int questionCount = Math.min(10, questions.size());
        score = 0;
        missedQuestions.clear();
        System.out.println("\n--- Spanish Vocabulary Quiz ---");
        System.out.println("Select the correct English meaning.\n");
        for (int i = 0; i < questionCount; i++) {
            Flashcard current = questions.get(i);
            System.out.println((i + 1) + ". What does \"" +
                    current.getSpanish() + "\" mean?");
            ArrayList<String> options = new ArrayList<>();
            options.add(current.getEnglish());

            while (options.size() < 4) {
                Flashcard randomCard =
                        vocabulary.get((int) (Math.random() * vocabulary.size()));

                if (!options.contains(randomCard.getEnglish())) {
                    options.add(randomCard.getEnglish());
                }
            }
            Collections.shuffle(options);
            for (int j = 0; j < options.size(); j++) {
                System.out.println((j + 1) + ". " + options.get(j));
            }
            System.out.print("Your answer (1-4): ");

            int answer;

            try {
                answer = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                answer = -1;
            }

            if (answer >= 1 && answer <= 4 &&
                    options.get(answer - 1).equals(current.getEnglish())) {
                System.out.println("Correct!\n");
                score++;
            } else {
                System.out.println("Wrong! The answer is: " +
                        current.getEnglish() + "\n");
                missedQuestions.add(current);
            }
        }
        System.out.println("--- Quiz Results ---");
        System.out.println("Your score: " + score + " out of " + questionCount);
        double percentage = (score * 100.0) / questionCount;
        System.out.printf("Percentage: %.1f%%%n", percentage);
        saveScore(questionCount);
    }
    private void saveScore(int totalQuestions) {
        try (PrintWriter writer = new PrintWriter(
                new FileWriter("scores.txt", true))) {
            writer.printf("Score: %d/%d (%.1f%%)%n",
                    score, totalQuestions,
                    (score * 100.0) / totalQuestions);

        } catch (IOException e) {
            System.out.println("Could not save your score: " + e.getMessage());
        }
    }
    public void reviewMissedQuestions() {
        System.out.println("\n--- Review missed Questions ---");

        if (missedQuestions.isEmpty()) {
            System.out.println("No missed questions to review. Great job!");
            return;
        }
        for (Flashcard card : missedQuestions) {
            System.out.println(card.getSpanish() + " = " + card.getEnglish());
        }
    }
    public void displayScores() {
        System.out.println("\n--- Saved Quiz Scores ---");

        try (Scanner fileScanner = new Scanner(
                new java.io.File("scores.txt"))) {
            boolean hasScores = false;

            while (fileScanner.hasNextLine()) {
                System.out.println(fileScanner.nextLine());
                hasScores = true;
            }
            if (!hasScores) {
                System.out.println("No scores have been saved yet.");
            }
        } catch (IOException e) {
            System.out.println("No score history found yet.");
        }
    }
}
