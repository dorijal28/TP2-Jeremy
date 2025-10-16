package EX5;

public class Pile {
    public Pile(){}

    private Maillon sommet;

    public void empiler(String s){
        Maillon a = new Maillon(s, sommet);
        sommet = a;
    }

    public String depiler(){
        String s = sommet.getValeur();
        sommet=sommet.getSuivant();
        return s;
    }

    public Maillon getSommet(){
        return sommet;
    }

    public boolean estVide(){
        return sommet==null;

    }
}
