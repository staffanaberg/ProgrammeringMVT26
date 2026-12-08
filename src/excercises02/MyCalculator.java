package excercises02;

import java.util.Scanner;

public class MyCalculator {

    static void main() {

        Scanner scan = new Scanner(System.in);
        double first = scan.nextDouble();
        double second = scan.nextDouble();
        //Datatyp variabelnamn = new konstuktor(parametrar, parametrar);
        Calculator calculator = new Calculator(first, second);

        double sum = calculator.add();

        System.out.println("Summan är: " +sum);

    }

}
