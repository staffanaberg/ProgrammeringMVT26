package excercises;

public class Excercise32 {

    static void main() {

        //Skapa ett program där talen 2, 4, 6, …, 100 skrivs ut.

        for(int i=2; i<=100; i += 2) {
            System.out.print(i + " ");
        }

        System.out.println("Nästa försök:");

        for(int i=0; i<50; i++) {
            System.out.println((i+1)*2);
        }
        //i+1 ->
        //1 -> 2
        //2 -> 4
        //3 -> 6

        //(i+1)*2
        //1*2 -> 2
        //2*2 -> 4
        //3*2 -> 6

    }

}
