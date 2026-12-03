package excercises;

public class Excercise03 {

    static void main() {
        //Skapa ett program där antal timmar är definierad i en variabel.
        //datatyp variabelNamn = värde;
        int hours = 1;

        //Programmet beräknar och skriver ut hur mycket det blir omvandlat till minuter resp. sekunder.
        //minuter = 60* antal timmar
        int minutes = 60*hours;

        //sekunder = 60* antal minuter
        int seconds = 60*minutes;

        //skriv ut antal minuter och sekunder
        System.out.println("Antal minuter: " +minutes);
        System.out.println("Antal sekunder: " +seconds);


    }

}
