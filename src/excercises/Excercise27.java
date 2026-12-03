package excercises;

public class Excercise27 {

    static void main() {

        //27.Skapa ett program som sparar tre tal (i tre olika variabler)
        int number1 = 4;
        int number2 = 1;
        int number3 = 6;

        //och avgör vilket tal som är minst. (jämföra dem i if-satser)
        /*
        if(number1 < number2) {
            if(number1 < number3) {
                System.out.println("Nummer 1 är minst");
            } else {
                System.out.println("Nummer 3 är minst");
            }
        } else {
            if(number2 < number3) {
                System.out.println("Nummer 2 är minst");
            } else {
                System.out.println("Nummer 3 är minst");
            }
        }*/

        if(number1 < number2 && number1 < number3) {
            System.out.println("Nummer 1 är minst");
        } else if(number2 < number3) {
            System.out.println("Nummer 2 är minst");
        } else {
            System.out.println("Nummer 3 är minst");
        }

        if(number1 < number2 && number1 < number3) {
            System.out.println("Nummer 1 är minst");
        }
        if(number2 < number1 && number2 < number3) {
            System.out.println("Nummer 2 är minst");
        }
        if(number3 < number2 && number3 < number1) {
            System.out.println("Nummer 3 är minst");
        }

        //Resultatet ska skrivas ut. (Skriv ut det talet som är minst)

    }

}
