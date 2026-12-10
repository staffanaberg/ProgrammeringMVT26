package excercises02;

import java.util.Scanner;

public class MyCalculator {

    static void main() {

        Scanner scan = new Scanner(System.in);

        double first = scan.nextDouble();
        double second = scan.nextDouble();
        //Datatyp variabelnamn = new konstuktor(parametrar, parametrar);
        Calculator calc = new Calculator(first, second);

        double sum = calc.add();
        double dif = calc.sub();
        double prod = calc.mul();
        double quot = calc.div();

        System.out.println("Summan är: " +sum);
        for(int i=0; i<sum; i++) {
            System.out.println("Differensen är: " + dif);
        }

        System.out.println(prod+sum);
        System.out.println(quot+dif);

    }

}
