package tn.esprit.backend;

public class BugDemo {

    public int longueur(String texte) {
        if (texte == null) {
            return texte.length(); // NullPointerException
        }
        return texte.length();
    }

    public boolean comparer(int a) {
        return a == a; // bug : compare a avec lui-même
    }
}
