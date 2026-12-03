package excercises;

public class Excercise04 {

    static void main() {
        //Uppgift 4: Skapa ett program där tre tal är definierade i var sin variabel.
        int number1 = 23;
        int number2 = 16;
        int number3 = 2201;

        //Programmet beräknar och skriver ut summan samt medelvärdet av de tre talen.
        //summan = tal1 + tal2 + tal3
        double sum = number1 + number2 + number3;

        //medelvärdet = summan/3
        double average = sum/3;

        System.out.println("Summan är: " +sum);
        System.out.println("Medelvärde är: " +average);


    }

}
