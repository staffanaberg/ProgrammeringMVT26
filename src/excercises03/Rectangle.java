package excercises03;

public class Rectangle {

    //deklarera attribut för bredd
    private int width;
    private int height;

    //Skapa en klass Rectangle.
    //Konstruktorn ska ta in bredd och höjd och spara dem i attribut.
    public Rectangle(int width, int height) {
    	this.width = width;
    	this.height = height;
    }

    //setWidth -> ändra på width till ett nytt värde
    //getWidth -> returnerar width
    //setHeight -> ändra på height till ett nytt värde
    //getHeight -> returnerar height

    //Skapa en metod calculateArea som returnerar rektangelns area
    //Ska jag returnera något? JA

    //Vilken datatyp ska jag returnera? int
    //datatyp: int
    //metod calculateArea
    //returnera width * height

    public int calculateArea() {
        return width * height;
    }

    //Skapa en metod calculatePerimeter som returnerar rektangelns omkrets.
    //
    //Vad ska jag ha för metodNamn: calculatePerimeter
    //Vad ska jag returnera: 2*(width + height) // width + width + height + height
    //Vilken datatyp ska jag returnera: int

    public int calculatePerimeter() {
        return 2*(width + height);
    }



}
