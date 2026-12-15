import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/**
 * Узагальнене сховище записів.
 *
 * @param <T> тип записів
 */
public class Repository<T> {
    private final List<T> items = new ArrayList<>();

    /**
     * Додає запис до сховища.
     */
    public void add(T item) {
        items.add(item);
    }

    /**
     * Повертає незмінну копію всіх записів.
     */
    public List<T> snapshot() {
        return List.copyOf(items);
    }

    /**
     * Знаходить записи за заданою умовою.
     */
    public List<T> find(Predicate<? super T> condition) {
        return items.stream()
                .filter(condition)
                .toList();
    }
}