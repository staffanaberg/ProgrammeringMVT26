package excercises02;

public class StudentList {

    static void main() {
        //Skapa ett objekt av klassen Student
        //Datatyp: Student
        //variabelnamn: charly
        //konstruktor: Student
        //parameter: String name, int grade
        //ett värde för name: "Charly" och ett värde för grade: 7
        Student charly = new Student("Charly", 7);
        Student student = new Student("Staffan", 3);

        //Skriv ut årskursen
        //Använd metoden som vi precis skapade på vår nya variabel
        charly.printName();
        charly.printGrade();
        charly.promote();
        charly.promote();
        charly.printGrade();

        System.out.println();

        student.printName();
        student.printGrade();
        student.printLevel();

        student.promote(); //öka årskurs med 1 + skriva ut årskurs och nivå
        student.promote();
        student.promote();
        student.promote();
        student.promote();
        student.promote();
        student.promote();
        student.promote();


    }

}
