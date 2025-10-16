package ex2;

public class Main {
    public static void main(String[] args) {
        Temps temps = new Temps(6,12,45);
        Temps temps2 = new Temps();

        temps2.heures = 4;
        temps2.minutes = 23;
        temps2.secondes = 16;
        temps.ajouterTemps(temps2);

        System.out.println(temps.heures);
        System.out.println(temps.minutes);
        System.out.println(temps.secondes);

    }
}
