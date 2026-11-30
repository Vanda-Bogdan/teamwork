import filereader.FileReader;
import menu.AutomobileConfig;
import menu.DisplayConfig;
import menu.EntityConfig;
import menu.ProductConfig;
import model.EntityBuilder;
import model.automobile.Automobile;
import model.display.Display;
import model.display.DisplayBuilder;
import model.product.Product;
import model.product.ProductBuilder;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.io.BufferedReader;
import java.io.StringReader;
import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class InputValidationTest {

    @ParameterizedTest
    @ValueSource(strings = {"  ;1;2", "B;0;2", "B;-1;2", "B;1;0", "B;NaN;2", "B;1;60.5"})
    void rejectsInvalidDisplay(String row) {
        assertRejectedByBoth(new DisplayConfig(), row, Display.DEFAULT_SORT);
    }

    @ParameterizedTest
    @ValueSource(strings = {";1;2", "B;0;2", "B;1;-1", "B;1;0", "B;1e309;2", "B;;2"})
    void rejectsInvalidAutomobile(String row) {
        assertRejectedByBoth(new AutomobileConfig(), row, Automobile.DEFAULT_SORT);
    }

    @ParameterizedTest
    @ValueSource(strings = {" ;1;2", "B;-1;2", "B;1;-1", "B;-Infinity;2", "B;abc;2", "B;1;2147483648"})
    void rejectsInvalidProduct(String row) {
        assertRejectedByBoth(new ProductConfig(), row, Product.DEFAULT_SORT);
    }

    private <T, B extends EntityBuilder<T>> void assertRejectedByBoth(
            EntityConfig<T, B> config, String row, Comparator<T> comparator) {
        B builder = config.createBuilder();
        FileReader<B> file = config.createFileReader(new BufferedReader(new StringReader("A;10;20\n" + row)));
        file.readData(builder);
        T previous = builder.build();

        assertThrows(IllegalArgumentException.class, () -> file.readData(builder));
        assertEquals(0, comparator.compare(previous, builder.build()));

        try (Scanner scanner = new Scanner(row.replace(';', '\n') + "\n")) {
            assertThrows(IllegalArgumentException.class, () -> config.createConsoleReader(scanner).readData(builder));
            assertEquals(0, comparator.compare(previous, builder.build()));
        }
    }

    @Test
    void acceptsBoundaryValuesFromBothSources() {
        Display display = new DisplayBuilder().setModel("A B").setDiagonal(0.5).setRefreshRate(1).build();
        assertAcceptedByBoth(new DisplayConfig(), "A B;0.5;1", display, Display.DEFAULT_SORT);
        assertAcceptedByBoth(new AutomobileConfig(), "A B;0.5;1", new Automobile("A B", 0.5, 1), Automobile.DEFAULT_SORT);
        assertAcceptedByBoth(new ProductConfig(), "A B;0;0", new Product("A B", 0, 0), Product.DEFAULT_SORT);
    }

    private <T, B extends EntityBuilder<T>> void assertAcceptedByBoth(
            EntityConfig<T, B> config, String row, T expected, Comparator<T> comparator) {
        B fromFile = config.createBuilder();
        config.createFileReader(new BufferedReader(new StringReader(row))).readData(fromFile);
        assertEquals(0, comparator.compare(expected, fromFile.build()));

        B fromConsole = config.createBuilder();
        try (Scanner scanner = new Scanner(row.replace(';', '\n'))) {
            config.createConsoleReader(scanner).readData(fromConsole);
            assertEquals(0, comparator.compare(expected, fromConsole.build()));
        }
    }

    @ParameterizedTest
    @ValueSource(strings = {"B;1", "B;1;", "B;1;2;", "B;1;2;extra"})
    void reportsMalformedRowAndCanReadTheFollowingRecord(String row) {
        ProductConfig config = new ProductConfig();
        ProductBuilder builder = config.createBuilder();
        String input = "A;10;20\n\n" + row + "\n C ; 0 ; 3 \n";
        FileReader<ProductBuilder> reader = config.createFileReader(new BufferedReader(new StringReader(input)));
        reader.readData(builder);
        Product previous = builder.build();

        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> reader.readData(builder));
        assertTrue(error.getMessage().contains("Строка 3:"));
        assertEquals(0, Product.DEFAULT_SORT.compare(previous, builder.build()));
        reader.readData(builder);
        assertEquals(0, Product.DEFAULT_SORT.compare(new Product("C", 0, 3), builder.build()));
        assertThrows(NoSuchElementException.class, () -> reader.readData(builder));
    }
}
