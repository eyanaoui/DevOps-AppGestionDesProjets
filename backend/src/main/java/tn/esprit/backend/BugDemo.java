package tn.esprit.backend;

public class BugDemo {

    public int longueur() {
        String texte = null;
        return texte.length(); // NullPointerException volontaire
    }
}
