package fr.telecom.paris.pace.core.ui;

public class Model {

    private int year = -1;
    public void dispose() {
    }

    public void startGame() {
        if (year == -1) {
            year = 1990;
        }
    }

    public int getYear() {
        return year;
    }

    public String getYearString() {
        return Integer.toString(year);
    }

    public int nextYear() {
        return year++;
    }

    public String getSecretDocumentSubject() {
        return "Secret Document";
    }

    public String getSecretDocumentContent() {
        return "This is a secret document";
    }
}
