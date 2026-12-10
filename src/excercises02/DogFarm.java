package excercises02;

public class DogFarm {

    static void main() {

        //Skapa ett objekt
        //Datatyp variabelnamn = new konstuktor(parametrar);
        //Fruit pear = new Fruit("Green");

        //Datatyp variabelnamn = new konstuktor();



        Dog fido = new Dog(); //sätter age = 0
        fido.printAge(); //skriv ut age:
        fido.setAge(15); //sätter age = 15

        fido.bark(); //Skriv ut Voff!: Voff!
        fido.printAge(); //Skriv ut age: 15

        Dog molly = new Dog(); //sätter age = 0
        fido.setAge(16); //sätter age = 16
        molly.setAge(20);
        System.out.println("Fidos ålder");
        fido.printAge(); //Skriv ut age: 16
        System.out.println("Mollys ålder");
        molly.printAge();
        molly.getHumanAge();
    }

}
