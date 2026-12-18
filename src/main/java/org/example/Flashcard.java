package org.example;
public class Flashcard {
    private String spanish;
    private String english;
    private String category;
    public Flashcard(String spanish, String english, String category) {
        this.spanish = spanish;
        this.english = english;
        this.category = category;
    }
    public String getSpanish() {
        return spanish;
    }
    public String getEnglish() {
        return english;
    }
    public String getCategory() {
        return category;
    }
    @Override
    public String toString() {
        return spanish+"="+english+"("+category+")";
    }
}
