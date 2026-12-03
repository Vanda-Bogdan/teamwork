package getdata;

import datareader.ConsoleReader;
import model.display.Display;
import model.display.DisplayBuilder;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

public class ManualDataStrategyTest {

   @Test
   @DisplayName("size = 1: возвращает один Display с заполненными полями")
   void shouldReturnOneDisplay() {
      DisplayBuilder displayBuilder = new DisplayBuilder();

      // Ручная реализация ConsoleReader: заполняет билдер без консоли
      ConsoleReader<DisplayBuilder> dataReader = b -> {
         b.setModel("Apple MacBook Air M5");
         b.setDiagonal(13.6);
         b.setRefreshRate(60);
      };

      ManualDataStrategy<Display, DisplayBuilder> strategy =
              new ManualDataStrategy<>(displayBuilder, dataReader, 1);

      List<Display> result = strategy.getData();

      assertEquals(1, result.size());
      assertEquals(13.6, result.getFirst().getDiagonal());
      assertEquals(60, result.getFirst().getRefreshRate());
      assertEquals("Apple MacBook Air M5", result.getFirst().getModel());
   }

   @Test
   @DisplayName("size = 2: возвращает два Display, readData вызывается дважды")
   void shouldReturnMultiDisplay() {
      DisplayBuilder displayBuilder = new DisplayBuilder();

      // Счётчик вызовов — проверяем, что readData вызван ровно size раз
      AtomicInteger calls = new AtomicInteger(0);

      // Каждый вызов заполняет билдер своими данными
      ConsoleReader<DisplayBuilder> dataReader = b -> {
         int n = calls.incrementAndGet();
         if (n == 1) {
            b.setModel("Apple MacBook Air M5");
            b.setDiagonal(13.6);
            b.setRefreshRate(60);
         } else {
            b.setModel("HONOR MagicBook X16 AMD 2025");
            b.setDiagonal(16.0);
            b.setRefreshRate(60);
         }
      };

      ManualDataStrategy<Display, DisplayBuilder> strategy =
              new ManualDataStrategy<>(displayBuilder, dataReader, 2);

      List<Display> result = strategy.getData();

      assertEquals(2, result.size());
      assertEquals("Apple MacBook Air M5", result.get(0).getModel());
      assertEquals(13.6, result.get(0).getDiagonal());
      assertEquals("HONOR MagicBook X16 AMD 2025", result.get(1).getModel());
      assertEquals(16.0, result.get(1).getDiagonal());
      assertEquals(2, calls.get());   // readData вызван ровно 2 раза
   }

   @Test
   @DisplayName("size = 0: пустой список, readData не вызывается")
   void shouldReturnZeroDisplay() {
      DisplayBuilder displayBuilder = new DisplayBuilder();

      AtomicInteger calls = new AtomicInteger(0);
      ConsoleReader<DisplayBuilder> dataReader = b -> calls.incrementAndGet();

      ManualDataStrategy<Display, DisplayBuilder> strategy =
              new ManualDataStrategy<>(displayBuilder, dataReader, 0);

      List<Display> result = strategy.getData();

      assertEquals(0, result.size());
      assertEquals(0, calls.get());   // readData НЕ вызывался
   }
}