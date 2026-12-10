package excercises03;

public class Geometry {

    static void main() {

        //Skapa nytt objekt:
        //Datatyp variabelnamn = new konstuktor(parametrar, parametrar);
        //Om vi skapar objekt av en egen klass Namn
        //Följer vi denna struktur för att skapa ett objekt:
        //Namn namn = new Namn();
        Rectangle rectangle = new Rectangle(50, 7);
        //width = 5, height = 7


        //hämta värden för arean och omkretsen
        // genom metoderna i uppgift 3 och 4.
        rectangle.calculateArea(); //width * height = 5 * 7 = 35
        //35;
        System.out.println(rectangle.calculateArea());
        int myArea = rectangle.calculateArea();
        System.out.println("Arean är: " +myArea);

        System.out.println("Omkretsen är: " +rectangle.calculatePerimeter());
        int myPerimeter = rectangle.calculatePerimeter();

        System.out.println(myPerimeter/12);

        // Skriv sedan ut dem.


    }

}
