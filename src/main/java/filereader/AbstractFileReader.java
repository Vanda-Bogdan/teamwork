package filereader;

import validator.InputValidator;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.NoSuchElementException;

public abstract class AbstractFileReader<B> implements FileReader<B> {

    protected final BufferedReader reader;
    private int lineNumber = 0;

    protected AbstractFileReader(BufferedReader reader) {
        this.reader = reader;
    }

    @Override
    public final void readData(B builder) {
        try {
            String line;
            do {
                line = reader.readLine();
                if (line == null) {
                    throw new NoSuchElementException("Файл закончился");
                }
                lineNumber++;
            } while (line.isBlank());

            String[] parts = line.split(";");
            if (parts.length != 3) {
                throw new IllegalArgumentException(
                        String.format("Строка %d: ожидалось 3 поля, разделённых ';', получено %d: '%s'",
                                lineNumber, parts.length, line));
            }

            String text    = InputValidator.parseNonEmpty(parts[0], "Текстовое поле");
            double decimal = InputValidator.parseRange(parts[1], "Дробное поле", -Double.MAX_VALUE, Double.MAX_VALUE);
            int integer    = InputValidator.parseRange(parts[2], "Целое поле", Integer.MIN_VALUE, Integer.MAX_VALUE);

            fill(builder, text, decimal, integer);

        } catch (IOException e) {
            throw new UncheckedIOException("Ошибка чтения файла (строка " + lineNumber + ")", e);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Строка " + lineNumber + ": " + e.getMessage(), e);
        }
    }

    protected abstract void fill(B builder, String text, double decimal, int integer);
}
