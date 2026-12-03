package excercises;

public class Excercise02 {

    static void main() {
        //2. En försäljare har delvis prestationslön.
        //Försäljningssumman ska vara definierad i en variabel.
        //datatyp variabelNamn = värde;
        int sales = 123456;

        //Han får 8000 kr per månad i grundlön (kanske också kan sparas i variabel?)
        int base = 8000;

        //Prestationsdelen är 9% av försäljningssumman
        //(9/100) * försäljningssumman
        //0.09 * försäljningssumman
        int performance = sales*9/100;

        //Skapa ett program som beräknar lönesumman under en period.
        //Prestationsdelen + Grundlönen
        int salary = performance + base;

        System.out.println(salary);


    }

}
