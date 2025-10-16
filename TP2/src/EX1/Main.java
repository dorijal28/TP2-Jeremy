package EX1;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        Client dupont = new Client (1, "Dupont");
        Client thibaut = new Client(2, "Pistou");

        System.out.println(dupont.getNom());
        System.out.println(dupont.getIdClient());
        System.out.println(dupont.getSociete());
        System.out.println(dupont.isActif());
        System.out.println(dupont.getPrenom());

        System.out.println(thibaut.getNom());
        System.out.println(thibaut.getIdClient());
        System.out.println(thibaut.getSociete());
        System.out.println(thibaut.isActif());
        System.out.println(thibaut.getPrenom());


    }
}