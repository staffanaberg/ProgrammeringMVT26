package excercises;

public class Excercise17 {

    static void main() {
        //Skapa ett program som sparar två tal
        double t = 12;
        double n = 0;

        //Om det andra talet (nämnaren) är 0

        if(n==0) {
            //ska ett felmeddelande ges
            System.out.println("Du får inte dividera med noll!");
        } else if(n==3) {
            System.out.println("N var 3");
        } else {
            //annars ska kvotenskrivas ut.
            System.out.println("Divisionen av talen blev: " +(t/n));
        }




    }

}
