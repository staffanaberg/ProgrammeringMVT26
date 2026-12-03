package excercises;

public class Excercise34 {

    static void main() {
        //34.Skapa ett program som skriver ut ett tal i taget med start ifrån 0.

        //0+0 = 0
        //0+1 = 1
        //1+2 = 3
        //3+3 = 6
        //6+4 = 10
        //10+5 = 15

        //Skapa en variabel för talet vi ökar
        int number = 0;
        //Skapa en variabel för summan
        int sum = 0;

        //Öka summan med talet
        //Öka talet med 1
        while(!(sum > 50)) {
            sum += number;
            System.out.println("number:" + number + " summan: " + sum);
            number++;
        }


        //Kontrollera om summan är större än 50

        //När summan av alla tidigare tal är mer än 50 ska programmet avsluta.
    }

}
