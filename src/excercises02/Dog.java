package excercises02;

public class Dog {

    private int age;

    public Dog() {
        age = 0;
    }

    public void bark() {
        System.out.println("Voff!");
    }

    //Skapa metoden setAge(int newAge)
    //public Fruit(String color) {
    //        this.color = color;
    //}
    public void setAge(int newAge) {
        age = newAge;
    }


    //Skapa metoden printAge()
    //Bara göra något eller även svara med information?
    //Bara göra något! dvs. skriv ut age => void
    public void printAge() {
        System.out.println(age);
    }

    public void getHumanAge() {
        System.out.println("Människoåldern blir: " +age*7);
    }
}
