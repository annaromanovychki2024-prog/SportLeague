import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

/**
 * Перевіряє роботу сховища та CSV-експортера.
 */
public class CsvExporterTest {

    public static void main(String[] args) throws DataStorageException {

        Repository<MatchRecord> repository = new Repository<>();

        repository.add(new MatchRecord("Карпати", "Динамо",
                LocalDate.of(2026, 8, 10), 2, 1, 1));
        repository.add(new MatchRecord("Шахтар", "Полісся",
                LocalDate.of(2026, 8, 12), 3, 0, 1));
        repository.add(new MatchRecord("Рух", "Верес",
                LocalDate.of(2026, 8, 15), 1, 1, 2));
        repository.add(new MatchRecord("Львів, ФК", "Зоря",
                LocalDate.of(2026, 8, 17), 2, 0, 2));
        repository.add(new MatchRecord("Колос", "Металіст",
                LocalDate.of(2026, 8, 20), 0, 1, 3));

        List<MatchRecord> records = repository.snapshot();

        CsvExporter<MatchRecord> exporter =
                new CsvExporter<>(MatchRecord.class);

        System.out.println("Матчів у 1 турі: "
                + repository.find(match -> match.getRound() == 1).size());

        exporter.export(records, Path.of("data", "matches.csv"));

        List<MatchRecord> imported = exporter.importCsv(
                Path.of("data", "matches.csv"),
                MatchRecord::fromCsv);

        System.out.println("Імпортовано записів: " + imported.size());
        System.out.println("Дані збігаються: " + records.equals(imported));

        try {
            MatchRecord.fromCsv("Львів,Динамо,не-дата,2,1,1");
            System.out.println("Помилку не виявлено!");
        } catch (Exception e) {
            System.out.println("Некоректний рядок успішно відхилено.");
        }

        System.out.println("Кількість записів: " + records.size());
        Repository<MatchRecord> emptyRepository = new Repository<>();
exporter.export(emptyRepository.snapshot(),
        Path.of("data", "empty.csv"));

System.out.println("Порожній CSV створено: "
        + java.nio.file.Files.exists(Path.of("data", "empty.csv")));
        System.out.println("CSV-файл успішно створено!");
    }
}