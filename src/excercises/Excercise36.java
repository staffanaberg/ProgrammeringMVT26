package excercises;

public class Excercise36 {

    static void main() {
        // Skapa ett program som räknar ut hur mycket man har på banken
        // under vart och ett av de följande 10 åren
        // om man sätter in 1000 kr.
        int money = 1000;
        // Räntan ska sparas och är densamma för alla åren.
        double rate = 1.07;

        //loopa 10 år och räkna ut det nya innehållet på kontot
        for(int i=0;i<10; i++) {
            money *= rate;
            System.out.println("Efter år " +(i+1) +": " + money);
        }

    }

}
