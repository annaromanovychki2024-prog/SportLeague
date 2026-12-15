
import java.time.LocalDate;
import java.util.List;

/** Перевірка запитів Stream API. */
public class StreamQueriesTest {

    public static void main(String[] args) {
        List<Match> matches = List.of(
            new LeagueMatch("Львів", "Динамо",
                    LocalDate.of(2026, 3, 1), 2, 1, 1, 5000),
            new LeagueMatch("Шахтар", "Полісся",
                    LocalDate.of(2026, 3, 2), 3, 0, 1, 7000),
            new LeagueMatch("Карпати", "Зоря",
                    LocalDate.of(2026, 3, 8), 1, 1, 2, 4000),
            new LeagueMatch("Рух", "Верес",
                    LocalDate.of(2026, 3, 9), 2, 0, 2, 3000),
            new LeagueMatch("Металіст", "Колос",
                    LocalDate.of(2026, 3, 15), 0, 1, 3, 2000),
            new LeagueMatch("Дніпро", "Олександрія",
                    LocalDate.of(2026, 3, 16), 4, 2, 3, 6000)
        );

        if (StreamQueries.filterByRound(matches, 1).size() != 2) {
            throw new AssertionError("Помилка фільтрації");
        }

        if (StreamQueries.scoresAsText(matches).size() != 6) {
            throw new AssertionError("Помилка перетворення рахунків");
        }

        if (StreamQueries.countByRound(matches).get(2) != 2) {
            throw new AssertionError("Помилка групування");
        }

        if (StreamQueries.totalHomeGoals(matches) != 12) {
            throw new AssertionError("Помилка підрахунку голів");
        }

        if (StreamQueries.findByTeams(matches, "Львів", "Динамо").isEmpty()) {
            throw new AssertionError("Помилка пошуку матчу");
        }

        if (!StreamQueries.filterByRound(List.of(), 1).isEmpty()
                || StreamQueries.totalHomeGoals(List.of()) != 0
                || StreamQueries.findByTeams(List.of(), "Львів", "Динамо").isPresent()) {
            throw new AssertionError("Помилка обробки порожнього списку");
        }
if (StreamQueries.topFive(matches).size() != 5) {
    throw new AssertionError("Помилка вибору топ-5");
}
        System.out.println("Усі тести успішно пройдено!");
    }
}
