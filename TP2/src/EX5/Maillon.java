package EX5;

public class Maillon {
    public String getValeur() {
        return valeur;
    }

    public Maillon getSuivant() {
        return suivant;
    }

    private String valeur;
    private Maillon suivant;
    public Maillon(String s, Maillon m) {
        valeur = s;
        suivant = m;
    }
}
