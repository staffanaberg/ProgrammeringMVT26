package excercises;

public class Excercise22 {

    static void main() {

        //.Skapa ett program som testar om ett sparat tal
        int number = 5;

        // Kontroll om det är 0-9
        // Större än eller lika med 0 samt Mindre än eller lika med 9
        // number >= 0 && number <= 9

        // men inte 5.
        // number != 5

        if(number >= 0 && number <= 9 && number != 5) {
            // Skriv ut lämplig text om det uppfyller ovan
            System.out.println("Talet är 0-9, men inte 5");
        } else {
            // Skriv ut en text om det inte uppfyller ovan
            System.out.println("Talet är inte 0-9 eller så är det 5");
        }













    }

}
