package ex2;

public class Temps {
    long heures;
    int minutes;
    int secondes;

    public Temps(){
    }
    public Temps(long heures, int minutes, int secondes){
        this.heures = heures;
        this.minutes = minutes;
        this.secondes = secondes;
        normaliser();
    }
    public Temps(long t){
        this.secondes= (int) t;
        normaliser();
    }


    public void normaliser(){
        this.minutes+=this.secondes/60;
        this.secondes=this.secondes%60;

        this.heures+=this.minutes/60;
        this.minutes=this.minutes%60;
    }

    public long conversion(){
        this.minutes+=this.heures*60;
        this.secondes+=this.minutes*60;
        return this.secondes;
    }

    public void ajouterTemps(Temps t ){
        this.heures+=t.heures;
        this.minutes+=t.minutes;
        this.secondes+=t.secondes;
        normaliser();
    }

}
