package org.example;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
public class VocabularyManager {
    private ArrayList<Flashcard> vocabulary;
    public VocabularyManager() {
        vocabulary = new ArrayList<>();
        loadDefaultVocabulary();
        loadVocabularyFromFile();
    }
    private void loadDefaultVocabulary() {
        vocabulary.add(new Flashcard("Hola", "Hello", "Greetings"));
        vocabulary.add(new Flashcard("Adiós", "Goodbye", "Greetings"));
        vocabulary.add(new Flashcard("Por favor", "Please", "Polite phrases"));
        vocabulary.add(new Flashcard("Gracias", "Thank you", "Polite phrases"));
        vocabulary.add(new Flashcard("De nada", "You're welcome", "Polite phrases"));
        vocabulary.add(new Flashcard("Perdón", "Excuse me", "Polite phrases"));
        vocabulary.add(new Flashcard("Sí", "Yes", "Basics"));
        vocabulary.add(new Flashcard("No", "No", "Basics"));
        vocabulary.add(new Flashcard("Agua", "Water", "Food and drinks"));
        vocabulary.add(new Flashcard("Comida", "Food", "Food and drinks"));
        vocabulary.add(new Flashcard("Café", "Coffee", "Food and drinks"));
        vocabulary.add(new Flashcard("Leche", "Milk", "Food and drinks"));
        vocabulary.add(new Flashcard("Pan", "Bread", "Food and drinks"));
        vocabulary.add(new Flashcard("La cuenta", "The bill", "Restaurant"));
        vocabulary.add(new Flashcard("¿Cuánto cuesta?", "How much does it cost?", "Shopping"));
        vocabulary.add(new Flashcard("¿Dónde está?", "Where is it?", "Directions"));
        vocabulary.add(new Flashcard("Baño", "Bathroom", "Places"));
        vocabulary.add(new Flashcard("Casa", "House", "Places"));
        vocabulary.add(new Flashcard("Amigo", "Friend", "People"));
        vocabulary.add(new Flashcard("Familia", "Family", "People"));
        vocabulary.add(new Flashcard("Buenos días", "Good morning", "Greetings"));
        vocabulary.add(new Flashcard("Buenas noches", "Good evening / Good night", "Greetings"));
        vocabulary.add(new Flashcard("Me llamo", "My name is", "Introductions"));
        vocabulary.add(new Flashcard("¿Cómo estás?", "How are you?", "Introductions"));
        vocabulary.add(new Flashcard("Estoy bien", "I am well", "Introductions"));
        vocabulary.add(new Flashcard("Por supuesto", "Of course", "Conversation"));
        vocabulary.add(new Flashcard("No entiendo", "I don't understand", "Conversation"));
        vocabulary.add(new Flashcard("Más despacio", "More slowly", "Conversation"));
        vocabulary.add(new Flashcard("Hoy", "Today", "Time"));
        vocabulary.add(new Flashcard("Mañana", "Tomorrow", "Time"));
        vocabulary.add(new Flashcard("Uno", "One", "Numbers"));
        vocabulary.add(new Flashcard("Dos", "Two", "Numbers"));
        vocabulary.add(new Flashcard("Tres", "Three", "Numbers"));
        vocabulary.add(new Flashcard("Me gusta", "I like it", "Useful phrases"));
    }
    public ArrayList<Flashcard> getVocabulary() {
        return vocabulary;
    }
    public void addFlashcard(String spanish, String english, String category) {
        vocabulary.add(new Flashcard(spanish, english, category));
        saveVocabularyToFile();
    }
    public void loadVocabularyFromFile() {
        File file = new File("data/vocabulary.txt");
        if (!file.exists()) {
            return;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\\|", 3);
                if (parts.length == 3) {
                    boolean alreadyExists = false;
                    for (Flashcard card : vocabulary) {
                        if (card.getSpanish().equalsIgnoreCase(parts[0])) {
                            alreadyExists = true;
                            break;
                        }
                    }

                    if (!alreadyExists) {
                        vocabulary.add(new Flashcard(
                                parts[0].trim(),
                                parts[1].trim(),
                                parts[2].trim()
                        ));
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Could not load vocabulary file: " + e.getMessage());
        }
    }
    public void saveVocabularyToFile() {
        File folder = new File("data");
        folder.mkdirs();

        try (PrintWriter writer = new PrintWriter(
                new FileWriter("data/vocabulary.txt"))) {

            for (Flashcard card : vocabulary) {
                writer.println(
                        card.getSpanish() + "|" +
                                card.getEnglish() + "|" +
                                card.getCategory()
                );
            }

        } catch (IOException e) {
            System.out.println("Could not save vocabulary");
        }
    }
    public void addVocabularyFromUser(Scanner scanner) {
        System.out.print("Enter the Spanish word or phrase: ");
        String spanish = scanner.nextLine().trim();
        System.out.print("Enter the English meaning: ");
        String english = scanner.nextLine().trim();
        System.out.print("Enter a category: ");
        String category = scanner.nextLine().trim();
        if (spanish.isEmpty() || english.isEmpty() || category.isEmpty()) {
            System.out.println("All fields are required. Word was not added.");
            return;
        }
        addFlashcard(spanish, english, category);
        System.out.println("Your new vocabulary word has been saved!");
    }
}
