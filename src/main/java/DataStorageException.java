/**
 * Виняток під час роботи зі сховищем або CSV-файлами.
 */
public class DataStorageException extends Exception {

    public DataStorageException(String message) {
        super(message);
    }

    public DataStorageException(String message, Throwable cause) {
        super(message, cause);
    }
}