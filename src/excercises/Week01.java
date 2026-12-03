package excercises;

public class Week01 {

    static void main() {
        //Skapa följande variabler:
        //Startvärden mellan 0-100
        //energy
        int energy = 76;
        //food
        //water
        int water = 92;

        //Programmet ska simulera 10 dagar.
        //water ska minska med 5
        for(int i=0; i<10; i++) {
            water -= 5;
            energy -= (100 - water) / 7;
        }

        System.out.println("Water: " + water);
        System.out.println("Energy: " +energy);

        if(energy>0) {
            System.out.println("Du överlevde");
        }

        //food ska minska med 5 - water/20
        //energy ska minska beroende på water/food

        //avbryta antingen efter 10 loopar eller om energy blir mindre än 0
        //skriv ut status och om vi har överlevt

    }

}
