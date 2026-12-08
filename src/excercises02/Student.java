package excercises02;

public class Student {

    //Deklarera attribut för namn och årskurs:
    //datatyp för namn: String
    //variabelnamn för namn: name
    //datatyp för årskurs: int
    //variabelnamn för årskurs: grade
    private String name;
    private int grade;


    //Konstruktor:
    //Vad heter vår class: Student
    public Student(String name, int grade) {
    	this.name = name;
    	this.grade = grade;
    }

    //Skapa en metod som kan skriva ut årskursen
    //"Svara med" "returna" "skicka tillbaka"
    //Ska vi returnera något eller bara göra något? - Bara göra något
    //Alltså metodmallen nedan med void
    public void printGrade() {
        System.out.println("Du går i årskurs: " +grade);
    }

    //metodNamn: printGrade
    //i vilket attributNamn finns årskursen: grade
    //Skriv ut det attributet mellan krullparenteserna (med sout)

    //Skapa en metod promote som ökar årskursen med 1.
    public void promote() {
        grade += 1;
    }

    public void printLevel() {
        //Om grade 1-3
        //Skriv ut: Du går i lågstadiet
        if(grade>=1 && grade<=3) {
            System.out.println("Du går i lågstadiet");
        } else if(grade>=4 && grade<=6) {
            System.out.println("Du går i mellanstadiet");
        } else if(grade>=7 && grade<=9) {
            System.out.println("Du går i högstadiet");
        } else {
            System.out.println("Något blev fel, hör av dig till din studiehandledare");
        }

        //Om grade 4-6
        //Skriv ut: Du går i mellanstadiet

        //Om grade 7-9
        //Skriv ut: Du går i högstadiet

        //Om grade är nåt annat
        //Skriv ut: Något blev fel, hör av dig till din studiehandledare

    }

    //Skapa en metod som kan skriva ut namnet på eleven
    public void printName() {
        System.out.println("Du heter: " +name);
    }


}
