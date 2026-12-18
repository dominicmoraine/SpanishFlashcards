package org.example;
import java.util.ArrayList;
import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        VocabularyManager manager = new VocabularyManager();
        Quiz quiz = new Quiz();
        boolean running = true;

        System.out.println("==================================");
        System.out.println("Spanish Flashcards");
        System.out.println("Easy spanish flashcards");
        System.out.println("==================================");

        while (running) {
            displayMenu();
            System.out.print("Choose an option (1-6): ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    studyFlashcards(manager.getVocabulary(), scanner);
                    break;
                case "2":
                    quiz.startQuiz(manager.getVocabulary(), scanner);
                    break;

                case "3":
                    quiz.reviewMissedQuestions();
                    break;
                case "4":
                    quiz.displayScores();
                    break;
                case "5":
                    manager.addVocabularyFromUser(scanner);
                    break;
                case "6":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice, please enter 1-6.");
            }
        }

        scanner.close();
    }

    public static void displayMenu() {
        System.out.println("\n========== Menu ==========");
        System.out.println("1. Study Spanish Flashcards");
        System.out.println("2. Take the Spanish Quiz");
        System.out.println("3. Review Missed Questions");
        System.out.println("4. View Quiz Scores");
        System.out.println("5. Add New Vocabulary");
        System.out.println("6. Exit");
        System.out.println("===============================");
    }
    public static void studyFlashcards(
            ArrayList<Flashcard> vocabulary, Scanner scanner) {

        if (vocabulary.isEmpty()) {
            System.out.println("No vocabulary cards are available.");
            return;
        }
        System.out.println("\n--- Spanish Flashcards ---");

        for (Flashcard card : vocabulary) {
            System.out.println("\nSpanish: " + card.getSpanish());
            System.out.print("Press Enter to reveal the English meaning.");
            scanner.nextLine();

            System.out.println("English: " + card.getEnglish());
            System.out.println("Category: " + card.getCategory());
        }
        System.out.println("\nYou finished reviewing the flashcards!");
    }
}
