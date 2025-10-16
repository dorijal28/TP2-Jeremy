package EX5;

public class Main1 {
    public static void main(String[] args) {
        Pile alphabet = new Pile();
        alphabet.empiler("a");
        alphabet.empiler("b");
        alphabet.empiler("c");
        alphabet.empiler("d");
        alphabet.empiler("e");
        
        Maillon m = alphabet.getSommet();
        while (m != null) {
            System.out.println(m.getValeur());
            m = m.getSuivant();
        }
        alphabet.depiler();
        alphabet.depiler();
    }
}
