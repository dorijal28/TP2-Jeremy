package EX5;

public class Pile1 {
    public Pile1(){}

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

    public String getSommet(){
        return sommet.getValeur();
    }

    public boolean estVide(){
        return sommet==null;

    }
}

