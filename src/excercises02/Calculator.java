package excercises02;

public class Calculator {
    //variabelnamn: number1, number2
    //datatyp: double/int
    //private datatyp variabelnamn;
    private double number1;
    private double number2;

    public Calculator(double number1, double number2) {
        this.number1 = number1;
        this.number2 = number2;
    }

    //metod som skriver ut addition för number1 och number2
    //skriv ut number1 + number2 i metoden
    //metodNamn: add


    //Vi fortsätter i Calculator och ändrar så att
    // metoderna istället för att skriva ut resultatet returnerar det.
    //Ska vi returnera något? - JA
    //Vilken datatyp är det på det som vi ska returnera? - double
    public double add() {
        return (number1 + number2);
    }

    public double sub() {
        return number1 - number2;
    }

    public double mul() {
        return number1 * number2;
    }

    public double div() {
        return number1 / number2;
    }

    // number1 - number2
    // 5.0 - 10.0 => -5.0 dvs. double

    public void add1() {
        System.out.println(number1 + number2);
    }






}
