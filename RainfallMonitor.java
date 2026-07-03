import java.util.Random;

public class RainfallMonitor {
    public static void main(String[] args) {
        Random random = new Random();
        double[] rainfall = new double[30];
        double total = 0;
        int wetDays = 0;

        for (int day = 0; day < 30; day++) {
            rainfall[day] = random.nextDouble() * 60; // 0 to 60 mm
            total += rainfall[day];
            if (rainfall[day] > 30) {
                wetDays++;
            }
        }

        double average = total / rainfall.length;

        System.out.printf("Total rainfall: %.2f mm%n", total);
        System.out.printf("Average rainfall: %.2f mm%n", average);
        System.out.println("Wet days (>30mm): " + wetDays);

        String outlook;
        if (total <= 300) {
            outlook = "Dry";
        } else if (total < 600) {
            outlook = "Normal";
        } else {
            outlook = "Flood-risk";
        }
        System.out.println("Monthly outlook: " + outlook);
    }
}
