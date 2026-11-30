import filereader.AutomobileFileReader;
import filereader.FileReader;
import getdata.FileDataStrategy;
import model.automobile.Automobile;
import model.automobile.AutomobileBuilder;
import model.display.Display;
import model.display.DisplayBuilder;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.function.Function;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
public class FileDataStrategyTest {



    @Test
    void shouldReturnMultiAutomobile(){

        AutomobileBuilder automobileBuilder = new AutomobileBuilder();
        Path path = Path.of("src/test/resources/Cars.txt");

        Function<BufferedReader, FileReader<AutomobileBuilder>> readerFactory = AutomobileFileReader::new;

        FileDataStrategy<Automobile, AutomobileBuilder> fileDataStrategy = new FileDataStrategy<>(automobileBuilder, readerFactory, path);

        List<Automobile> automobiles = fileDataStrategy.getData();

        assertEquals(3, automobiles.size());

    }

    @Test
    void shouldReturnOneAutomobile(){

        AutomobileBuilder automobileBuilder = new AutomobileBuilder();
        Path path = Path.of("src/test/resources/Car.txt");

        Function<BufferedReader, FileReader<AutomobileBuilder>> readerFactory = AutomobileFileReader::new;

        FileDataStrategy<Automobile, AutomobileBuilder> fileDataStrategy = new FileDataStrategy<>(automobileBuilder, readerFactory, path);

        List<Automobile> automobiles = fileDataStrategy.getData();

        assertEquals(1, automobiles.size());

    }

    @Test
    void shouldReturnZeroAutomobile(){

        AutomobileBuilder automobileBuilder = new AutomobileBuilder();
        Path path = Path.of("src/test/resources/ZeroCar.txt");

        Function<BufferedReader, FileReader<AutomobileBuilder>> readerFactory = AutomobileFileReader::new;

        FileDataStrategy<Automobile, AutomobileBuilder> fileDataStrategy = new FileDataStrategy<>(automobileBuilder, readerFactory, path);

        assertThrows(UncheckedIOException.class, fileDataStrategy::getData);

    }
}
