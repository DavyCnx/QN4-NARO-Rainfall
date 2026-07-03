import java.util.Random;

public class LoopDemo {

    // for loop: best when we already know the count (30 days).
    static double[] recordWithForLoop() {
        Random random = new Random();
        double[] rainfall = new double[30];
        for (int day = 0; day < 30; day++) {
            rainfall[day] = random.nextDouble() * 60;
        }
        return rainfall;
    }

    // while loop: best when the stop condition isn't just a fixed count.
    static double[] recordWithWhileLoop() {
        Random random = new Random();
        double[] rainfall = new double[30];
        int day = 0;
        boolean stationOnline = true;
        while (day < 30 && stationOnline) {
            rainfall[day] = random.nextDouble() * 60;
            stationOnline = true; // pretend the station stays online here
            day++;
        }
        return rainfall;
    }

    public static void main(String[] args) {
        double[] forResult = recordWithForLoop();
        double[] whileResult = recordWithWhileLoop();
        System.out.println("for-loop day 1 reading: " + forResult[0]);
        System.out.println("while-loop day 1 reading: " + whileResult[0]);
    }
}
