
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Path input = Path.of("data/input.csv");
        Path output = Path.of("out/report.txt");

        List<Match> matches = new ArrayList<>();
        List<String> errors = new ArrayList<>();

        try {
            List<String> lines = Files.readAllLines(input, StandardCharsets.UTF_8);

            for (int i = 0; i < lines.size(); i++) {
                try {
                    matches.add(Match.fromCsv(lines.get(i)));
                } catch (IllegalArgumentException e) {
                    errors.add("Рядок " + (i + 1) + ": " + e.getMessage());
                }
            }

            int totalGoals = 0;
            int totalAttendance = 0;
            int maxAttendance = 0;

            for (Match match : matches) {
                totalGoals += match.getTotalGoals();
                totalAttendance += match.getAttendance();
                maxAttendance = Math.max(maxAttendance, match.getAttendance());
            }

            int count = matches.size();
            double averageGoals = count == 0 ? 0 : (double) totalGoals / count;

            ScoreAttendance statistics = new ScoreAttendance(
                count,
                totalGoals,
                averageGoals,
                totalAttendance,
                maxAttendance
            );

            StringBuilder report = new StringBuilder();
            report.append("ЗВІТ СПОРТИВНОЇ ЛІГИ\n");
            report.append("Кількість коректних матчів: ")
                  .append(statistics.matchCount()).append("\n");
            report.append("Загальна кількість голів: ")
                  .append(statistics.totalGoals()).append("\n");
            report.append("Середня кількість голів: ")
                  .append(String.format("%.2f", statistics.averageGoals())).append("\n");
            report.append("Сумарна відвідуваність: ")
                  .append(statistics.totalAttendance()).append("\n");
            report.append("Найбільша відвідуваність: ")
                  .append(statistics.maxAttendance()).append("\n");
            report.append("Кількість помилок: ").append(errors.size()).append("\n");

            for (String error : errors) {
                report.append(error).append("\n");
            }

            Files.createDirectories(output.getParent());
            Files.writeString(output, report.toString(), StandardCharsets.UTF_8);

            System.out.println(report);
            demonstratePolymorphism();

                } catch (IOException e) {
            System.out.println("Помилка роботи з файлом: " + e.getMessage());
        }
    }
    private static void demonstratePolymorphism() {
    List<Match> examples = List.of(
        new LeagueMatch("Львів", "Динамо", 2, 1, 10000),
        new PlayoffMatch("Шахтар", "Карпати", 1, 0, 15000)
    );

    System.out.println("\nПеревірка поліморфізму:");

    for (Match match : examples) {
        System.out.println(
            match.getKind().getLabel() + ": "
            + match.calculatePoints() + " очки"
        );
    }
}
}
