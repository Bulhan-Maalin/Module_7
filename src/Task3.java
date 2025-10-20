import java.util.Random;
public class Task3 {
    public static void main(String[] args) {
        Random rand = new Random();
        int dieRoll1;
        int dieRoll2;
        int dieRoll3;
        int sumOfRolls;
        boolean tripleChecker = false;
        int numOfLoops = 1;

        System.out.printf("%-10s%-10s%-10s%-10s%-10s%n", "Roll", "Die1", "Die2", "Die3", "Sum");
        System.out.printf("--------------------------------------------");

        do {
            dieRoll1 = rand.nextInt(6) + 1;
            dieRoll2 = rand.nextInt(6) + 1;
            dieRoll3 = rand.nextInt(6) + 1;
            if (dieRoll1 == dieRoll2 && dieRoll2 == dieRoll3) {
                tripleChecker = true;
            }
            sumOfRolls = dieRoll1 + dieRoll2 + dieRoll3;
            System.out.printf("\n%-10d%-10d%-10d%-10d%-10d%n", numOfLoops, dieRoll1, dieRoll2, dieRoll3, sumOfRolls);
            numOfLoops++;

        } while (tripleChecker == false);

    }
}
