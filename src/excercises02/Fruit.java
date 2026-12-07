package excercises02;

public class Fruit {
    //Skapa ett attributet som kan innehålla text och som heter color
    //Deklarera attribut:
    //private datatyp variabelnamn;
    //private String address;
    //private int number;

    private String color;

    public Fruit(String color) {
        this.color = color;
    }

    public void print() {
        System.out.println("Färgen är: " +color);
    }


}
