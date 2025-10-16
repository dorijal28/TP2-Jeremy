package EX5;


import java.util.Random;

public class Main2 {
    public static void main(String[] args) {
        Pile number = new Pile();
        for (int i = 0; i < 5; i++) {
            Random rand = new Random();
            int r = rand.nextInt(100);
            number.empiler(String.valueOf(r));
        }

        Maillon m = number.getSommet();
        while (m != null) {
            System.out.println(m.getValeur());
            m = m.getSuivant();
        }

        number.depiler();
        number.depiler();

        Maillon m2 = number.getSommet();
        while (m2 != null) {
            System.out.println(m2.getValeur());
            m2 = m2.getSuivant();
        }

    }
}
