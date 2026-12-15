
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

/** Запити до матчів за допомогою Stream API. */
public class StreamQueries {

    // Матчі заданого туру
    public static List<Match> filterByRound(List<Match> matches, int round) {
        return matches.stream()
                .filter(match -> match.getRound() == round)
                .collect(Collectors.toList());
    }

    // Рахунки матчів у текстовому форматі
    public static List<String> scoresAsText(List<Match> matches) {
        return matches.stream()
                .map(match -> match.getHomeScore() + ":" + match.getAwayScore())
                .collect(Collectors.toList());
    }

    // Кількість матчів у кожному турі
    public static Map<Integer, Long> countByRound(List<Match> matches) {
        return matches.stream()
                .collect(Collectors.groupingBy(
                        Match::getRound,
                        Collectors.counting()
                ));
    }

    // Статистика забитих господарями голів
    public static int totalHomeGoals(List<Match> matches) {
        return matches.stream()
                .mapToInt(Match::getHomeScore)
                .sum();
    }

    // Пошук матчу за двома командами
    public static Optional<Match> findByTeams(
            List<Match> matches, String homeTeam, String awayTeam) {
        return matches.stream()
                .filter(match -> match.getHomeTeam().equalsIgnoreCase(homeTeam)
                        && match.getAwayTeam().equalsIgnoreCase(awayTeam))
                .findFirst();
    }
    // Сортування за різницею голів і датою
public static List<Match> topFive(List<Match> matches) {
    return matches.stream()
            .sorted((a, b) -> {
                int differenceA = Math.abs(a.getHomeScore() - a.getAwayScore());
                int differenceB = Math.abs(b.getHomeScore() - b.getAwayScore());

                int result = Integer.compare(differenceB, differenceA);

                if (result == 0) {
                    return a.getDate().compareTo(b.getDate());
                }

                return result;
            })
            .limit(5)
            .collect(Collectors.toList());
}
}
