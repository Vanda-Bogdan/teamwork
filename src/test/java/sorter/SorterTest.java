package sorter;

import model.automobile.Automobile;
import model.display.Display;
import model.product.Product;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для Sorter.sort(List<T>, Comparator<T>).
 */
public class SorterTest {

    // =====================================================================
    // Display
    // =====================================================================

    @Nested
    @DisplayName("Display")
    class DisplayTests {

        private List<Display> sample() {
            return new ArrayList<>(List.of(
                    new Display("B", 24.0, 144),
                    new Display("A", 27.0, 60),
                    new Display("C", 22.0, 240),
                    new Display("A", 24.0, 75),
                    new Display("B", 24.0, 60)));
        }

        @Test
        @DisplayName("DEFAULT_SORT: model -> diagonal -> refreshRate")
        void defaultSort() {
            List<Display> list = sample();

            Sorter.sort(list, Display.DEFAULT_SORT);

            assertEquals(List.of(
                    new Display("A", 24.0, 75),
                    new Display("A", 27.0, 60),
                    new Display("B", 24.0, 60),
                    new Display("B", 24.0, 144),
                    new Display("C", 22.0, 240)), list);
        }

        @Test
        @DisplayName("BY_MODEL: только по модели")
        void byModel() {
            List<Display> list = sample();

            Sorter.sort(list, Display.BY_MODEL);

            assertEquals(List.of("A", "A", "B", "B", "C"),
                    list.stream().map(Display::getModel).toList());
        }

        @Test
        @DisplayName("BY_DIAGONAL: возрастание диагонали")
        void byDiagonal() {
            List<Display> list = sample();

            Sorter.sort(list, Display.BY_DIAGONAL);

            assertEquals(List.of(22.0, 24.0, 24.0, 24.0, 27.0),
                    list.stream().map(Display::getDiagonal).toList());
        }

        @Test
        @DisplayName("BY_REFRESH_RATE: возрастание частоты")
        void byRefreshRate() {
            List<Display> list = sample();

            Sorter.sort(list, Display.BY_REFRESH_RATE);

            assertEquals(List.of(60, 60, 75, 144, 240),
                    list.stream().map(Display::getRefreshRate).toList());
        }

        @Test
        @DisplayName("DEFAULT_SORT на LinkedList даёт тот же порядок")
        void defaultSortOnLinkedList() {
            List<Display> list = new LinkedList<>(sample());

            Sorter.sort(list, Display.DEFAULT_SORT);

            assertEquals(List.of(
                    new Display("A", 24.0, 75),
                    new Display("A", 27.0, 60),
                    new Display("B", 24.0, 60),
                    new Display("B", 24.0, 144),
                    new Display("C", 22.0, 240)), list);
        }
    }

    // =====================================================================
    // Automobile
    // =====================================================================

    @Nested
    @DisplayName("Automobile")
    class AutomobileTests {

        private List<Automobile> sample() {
            return new ArrayList<>(List.of(
                    new Automobile("Lada", 90.0, 2010),
                    new Automobile("BMW", 300.0, 2020),
                    new Automobile("Audi", 250.0, 2018),
                    new Automobile("BMW", 150.0, 2015),
                    new Automobile("Lada", 90.0, 2005)));
        }

        @Test
        @DisplayName("DEFAULT_SORT: model -> year -> power")
        void defaultSort() {
            List<Automobile> list = sample();

            Sorter.sort(list, Automobile.DEFAULT_SORT);

            assertEquals(List.of(
                    new Automobile("Audi", 250.0, 2018),
                    new Automobile("BMW", 150.0, 2015),
                    new Automobile("BMW", 300.0, 2020),
                    new Automobile("Lada", 90.0, 2005),
                    new Automobile("Lada", 90.0, 2010)), list);
        }

        @Test
        @DisplayName("BY_YEAR: возрастание года")
        void byYear() {
            List<Automobile> list = sample();

            Sorter.sort(list, Automobile.BY_YEAR);

            assertEquals(List.of(2005, 2010, 2015, 2018, 2020),
                    list.stream().map(Automobile::getYear).toList());
        }

        @Test
        @DisplayName("BY_POWER: возрастание мощности")
        void byPower() {
            List<Automobile> list = sample();

            Sorter.sort(list, Automobile.BY_POWER);

            assertEquals(List.of(90.0, 90.0, 150.0, 250.0, 300.0),
                    list.stream().map(Automobile::getEnginePower).toList());
        }

        @Test
        @DisplayName("BY_MODEL: последовательность моделей")
        void byModel() {
            List<Automobile> list = sample();

            Sorter.sort(list, Automobile.BY_MODEL);

            assertEquals(List.of("Audi", "BMW", "BMW", "Lada", "Lada"),
                    list.stream().map(Automobile::getModel).toList());
        }
    }

    // =====================================================================
    // Product
    // =====================================================================

    @Nested
    @DisplayName("Product")
    class ProductTests {

        private List<Product> sample() {
            return new ArrayList<>(List.of(
                    new Product("Bread", 2.5, 10),
                    new Product("Apple", 1.0, 50),
                    new Product("Milk", 3.0, 5),
                    new Product("Bread", 2.5, 3),
                    new Product("Apple", 1.5, 50)));
        }

        @Test
        @DisplayName("DEFAULT_SORT: name -> price -> quantity")
        void defaultSort() {
            List<Product> list = sample();

            Sorter.sort(list, Product.DEFAULT_SORT);

            assertEquals(List.of(
                    new Product("Apple", 1.0, 50),
                    new Product("Apple", 1.5, 50),
                    new Product("Bread", 2.5, 3),
                    new Product("Bread", 2.5, 10),
                    new Product("Milk", 3.0, 5)), list);
        }

        @Test
        @DisplayName("BY_NAME: последовательность имён")
        void byName() {
            List<Product> list = sample();

            Sorter.sort(list, Product.BY_NAME);

            assertEquals(List.of("Apple", "Apple", "Bread", "Bread", "Milk"),
                    list.stream().map(Product::getName).toList());
        }

        @Test
        @DisplayName("BY_PRICE: возрастание цены")
        void byPrice() {
            List<Product> list = sample();

            Sorter.sort(list, Product.BY_PRICE);

            assertEquals(List.of(1.0, 1.5, 2.5, 2.5, 3.0),
                    list.stream().map(Product::getPrice).toList());
        }

        @Test
        @DisplayName("BY_QUANTITY: возрастание количества")
        void byQuantity() {
            List<Product> list = sample();

            Sorter.sort(list, Product.BY_QUANTITY);

            assertEquals(List.of(3, 5, 10, 50, 50),
                    list.stream().map(Product::getQuantity).toList());
        }
    }

    // =====================================================================
    // Общие случаи Sorter.sort
    // =====================================================================

    @Nested
    @DisplayName("Общие случаи")
    class General {

        @Test
        @DisplayName("Пустой список Display остаётся пустым")
        void emptyDisplayList() {
            List<Display> list = new ArrayList<>();
            Sorter.sort(list, Display.DEFAULT_SORT);
            assertTrue(list.isEmpty());
        }

        @Test
        @DisplayName("Один Display не меняется")
        void singleDisplay() {
            Display d = new Display("A", 24.0, 60);
            List<Display> list = new ArrayList<>(List.of(d));
            Sorter.sort(list, Display.DEFAULT_SORT);
            assertEquals(List.of(d), list);
        }

        @Test
        @DisplayName("Список Automobile сортируется in-place, размер сохраняется")
        void automobileSizePreserved() {
            List<Automobile> list = new ArrayList<>(List.of(
                    new Automobile("Lada", 90.0, 2010),
                    new Automobile("BMW", 300.0, 2020),
                    new Automobile("Audi", 250.0, 2018)));
            Sorter.sort(list, Automobile.DEFAULT_SORT);
            assertEquals(3, list.size());
        }

        @Test
        @DisplayName("Сортировка Product на LinkedList даёт тот же порядок")
        void productOnLinkedList() {
            List<Product> list = new LinkedList<>(List.of(
                    new Product("Milk", 3.0, 5),
                    new Product("Apple", 1.0, 50),
                    new Product("Bread", 2.5, 10)));

            Sorter.sort(list, Product.DEFAULT_SORT);

            assertEquals(List.of(
                    new Product("Apple", 1.0, 50),
                    new Product("Bread", 2.5, 10),
                    new Product("Milk", 3.0, 5)), list);
        }
    }
}