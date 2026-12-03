package excercises;

public class Excercise39 {

    static void main() {

        //Skapa ett program som har sparat ett pris på 1500 kr.
        double price = 1500;

        int i = 0;
        // Till detta pris kan man få rabatt
        //på 20 %.
        double actualPrice = price*0.8;
        System.out.println(actualPrice);
        i++;
        actualPrice = actualPrice*0.8;
        System.out.println(actualPrice);
        i++;
        actualPrice = actualPrice*0.8;
        System.out.println(actualPrice);
        i++;
        actualPrice = actualPrice*0.8;
        System.out.println(actualPrice);
        i++;
        actualPrice = actualPrice*0.8;
        System.out.println(actualPrice);
        i++;

        System.out.println("Efter: " +i +" loopar");

        //Hur loopar vi så att vi kan fortsätta tills vi går under 100?

        //Hålla koll på hur många loopar vi har gjort


        // Dessa rabatter går att kombinera. Skriv ut hur många rabatter man behöver
        //använda för att priset ska bli mindre än 100 kr.


    }

}
