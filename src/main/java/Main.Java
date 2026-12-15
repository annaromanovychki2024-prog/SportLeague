
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Main {

    public static void main(String[] args) {
        Path input = Path.of("data/input.csv");
        Path output = Path.of("out/report.txt");

        int validCount = 0;
        int totalGoals = 0;
        int totalAttendance = 0;
        int maxAttendance = 0;

        List<String> errors = new ArrayList<>();

        try {
            List<String> lines = Files.readAllLines(input, StandardCharsets.UTF_8);

            for (int i = 0; i < lines.size(); i++) {
                String[] fields = lines.get(i).split(";", -1);

                if (fields.length != 5) {
                    errors.add("Рядок " + (i + 1) + ": неправильна кількість полів");
                    continue;
                }

                if (fields[0].isBlank() || fields[1].isBlank()) {
                    errors.add("Рядок " + (i + 1) + ": порожня назва команди");
                    continue;
                }

                try {
                    int homeScore = Integer.parseInt(fields[2].trim());
                    int awayScore = Integer.parseInt(fields[3].trim());
                    int attendance = Integer.parseInt(fields[4].trim());

                    if (homeScore < 0 || awayScore < 0 || attendance < 0) {
                        errors.add("Рядок " + (i + 1) + ": від'ємне значення");
                        continue;
                    }

                    validCount++;
                    totalGoals += homeScore + awayScore;
                    totalAttendance += attendance;
                    maxAttendance = Math.max(maxAttendance, attendance);

                } catch (NumberFormatException e) {
                    errors.add("Рядок " + (i + 1) + ": неправильний числовий формат");
                }
            }

            double averageGoals = validCount == 0
                    ? 0.0
                    : (double) totalGoals / validCount;

            StringBuilder report = new StringBuilder();

            report.append("Кількість коректних записів: ")
                    .append(validCount).append("\n");

            report.append(String.format(Locale.ROOT,
                    "Середня кількість голів: %.2f%n", averageGoals));

            report.append("Найбільша відвідуваність: ")
                    .append(maxAttendance).append("\n");

            report.append("Сумарна відвідуваність: ")
                    .append(totalAttendance).append("\n");

            report.append("Кількість помилок: ")
                    .append(errors.size()).append("\n");

            for (String error : errors) {
                report.append(error).append("\n");
            }

            System.out.println(report);

            Files.createDirectories(output.getParent());
            Files.writeString(output, report.toString(), StandardCharsets.UTF_8);

            System.out.println("Звіт збережено у файлі out/report.txt");

        } catch (IOException e) {
            System.out.println("Помилка роботи з файлом: " + e.getMessage());
        }
    }
}
