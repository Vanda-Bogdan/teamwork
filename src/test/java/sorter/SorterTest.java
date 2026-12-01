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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Тесты для {@link Sorter#sort} и {@link Sorter#sortOnlyEvenValues}.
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

        @Test
        @DisplayName("[Доп. 1] чётная частота: нечётные на месте, чётные по возрастанию частоты")
        void sortOnlyEvenByRefreshRate() {
            List<Display> list = new ArrayList<>(List.of(
                    new Display("odd-61", 24.0, 61),
                    new Display("even-240", 27.0, 240),
                    new Display("odd-75", 22.0, 75),
                    new Display("even-60", 24.0, 60),
                    new Display("odd-145", 24.0, 145)));

            Sorter.sortOnlyEvenValues(
                    list,
                    Display.BY_REFRESH_RATE,
                    d -> d.getRefreshRate() % 2 == 0);

            assertEquals(List.of(61, 75, 145), List.of(
                    list.get(0).getRefreshRate(),
                    list.get(2).getRefreshRate(),
                    list.get(4).getRefreshRate()));
            assertIterableEquals(List.of(60, 240), List.of(
                    list.get(1).getRefreshRate(),
                    list.get(3).getRefreshRate()));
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

        @Test
        @DisplayName("[Доп. 1] чётный год: нечётные на месте, чётные по возрастанию года")
        void sortOnlyEvenByYear() {
            List<Automobile> list = new ArrayList<>(List.of(
                    new Automobile("A", 100.0, 2019),
                    new Automobile("B", 100.0, 2020),
                    new Automobile("C", 100.0, 2017),
                    new Automobile("D", 100.0, 2018),
                    new Automobile("E", 100.0, 2015)));

            Sorter.sortOnlyEvenValues(
                    list,
                    Automobile.BY_YEAR,
                    a -> a.getYear() % 2 == 0);

            assertEquals(List.of(2019, 2017, 2015), List.of(
                    list.get(0).getYear(),
                    list.get(2).getYear(),
                    list.get(4).getYear()));
            assertIterableEquals(List.of(2018, 2020), List.of(
                    list.get(1).getYear(),
                    list.get(3).getYear()));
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

        @Test
        @DisplayName("[Доп. 1] чётное количество: нечётные на месте, чётные по возрастанию количества")
        void sortOnlyEvenByQuantity() {
            List<Product> list = new ArrayList<>(List.of(
                    new Product("odd-5", 1.0, 5),
                    new Product("even-8", 1.0, 8),
                    new Product("odd-3", 1.0, 3),
                    new Product("even-2", 1.0, 2),
                    new Product("odd-7", 1.0, 7)));

            Sorter.sortOnlyEvenValues(
                    list,
                    Product.BY_QUANTITY,
                    p -> p.getQuantity() % 2 == 0);

            assertEquals(List.of(5, 3, 7), List.of(
                    list.get(0).getQuantity(),
                    list.get(2).getQuantity(),
                    list.get(4).getQuantity()));
            assertIterableEquals(List.of(2, 8), List.of(
                    list.get(1).getQuantity(),
                    list.get(3).getQuantity()));
        }
    }

    // =====================================================================
    // Общие случаи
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

        @Test
        @DisplayName("[Доп. 1] без чётных количеств список Product не меняется")
        void sortOnlyEvenWhenNoEvens() {
            List<Product> products = new ArrayList<>(List.of(
                    new Product("A", 1.0, 1),
                    new Product("B", 1.0, 3),
                    new Product("C", 1.0, 5)));
            List<Product> expected = List.of(
                    new Product("A", 1.0, 1),
                    new Product("B", 1.0, 3),
                    new Product("C", 1.0, 5));

            Sorter.sortOnlyEvenValues(
                    products,
                    Product.BY_QUANTITY,
                    p -> p.getQuantity() % 2 == 0);

            assertEquals(expected, products);
        }
    }
}