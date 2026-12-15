import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Експортує об'єкти у CSV за допомогою анотацій CsvColumn.
 *
 * @param <T> тип об'єктів
 */
public class CsvExporter<T> {

    private final Class<T> type;

    public CsvExporter(Class<T> type) {
        this.type = type;
    }

    public void export(List<T> records, Path path)
            throws DataStorageException {

        try {
            List<Field> fields = new ArrayList<>();

            for (Field field : type.getDeclaredFields()) {
                if (field.isAnnotationPresent(CsvColumn.class)) {
                    fields.add(field);
                }
            }

            fields.sort(Comparator.comparing(
                    field -> field.getAnnotation(CsvColumn.class).value()
            ));

            List<String> lines = new ArrayList<>();

            lines.add(String.join(",",
                    fields.stream()
                            .map(field -> escape(
                                    field.getAnnotation(CsvColumn.class).value()))
                            .toList()));

            for (T record : records) {
                List<String> values = new ArrayList<>();

                for (Field field : fields) {
                    field.setAccessible(true);
                    values.add(escape(String.valueOf(field.get(record))));
                }

                lines.add(String.join(",", values));
            }

            Files.write(path, lines, StandardCharsets.UTF_8);

        } catch (Exception e) {
            throw new DataStorageException(
                    "Не вдалося експортувати CSV-файл", e);
        }
    }

    private String escape(String value) {
        if (value.contains(",") || value.contains("\"")
                || value.contains("\n") || value.contains("\r")) {
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }
    /**
 * Імпортує записи з CSV-файлу.
 */
public List<T> importCsv(Path path,
                         java.util.function.Function<String, T> parser)
        throws DataStorageException {
    try {
        List<String> lines = Files.readAllLines(
                path, StandardCharsets.UTF_8);

        List<T> records = new ArrayList<>();

        for (int i = 1; i < lines.size(); i++) {
            if (lines.get(i).isBlank()) {
                continue;
            }
            records.add(parser.apply(lines.get(i)));
        }

        return records;

    } catch (Exception e) {
        throw new DataStorageException(
                "Не вдалося імпортувати CSV-файл", e);
    }
}
}