import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class TemperatureAnalysis {
    public static void main(String[] args) throws IOException {
        Path inputFile = Path.of(args.length > 0 ? args[0] : "temperatures.txt");
        List<Double> temperatures = readTemperatures(inputFile);

        if (temperatures.isEmpty()) {
            throw new IllegalArgumentException("The temperature file contains no readings.");
        }

        double minimum = temperatures.get(0);
        double maximum = temperatures.get(0);
        double sum = 0;

        for (double temperature : temperatures) {
            minimum = Math.min(minimum, temperature);
            maximum = Math.max(maximum, temperature);
            sum += temperature;
        }

        double average = sum / temperatures.size();
        System.out.println("Minimum temperature: " + minimum);
        System.out.println("Maximum temperature: " + maximum);
        System.out.printf(Locale.ROOT, "Average temperature: %.2f%n", average);
    }

    private static List<Double> readTemperatures(Path inputFile) throws IOException {
        List<Double> temperatures = new ArrayList<>();
        try (Scanner scanner = new Scanner(inputFile)) {
            scanner.useLocale(Locale.ROOT);
            while (scanner.hasNext()) {
                if (!scanner.hasNextDouble()) {
                    throw new IllegalArgumentException(
                            "Invalid temperature value in file: " + scanner.next());
                }
                temperatures.add(scanner.nextDouble());
            }
        }
        return temperatures;
    }
}
