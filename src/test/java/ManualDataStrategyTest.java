import datareader.ConsoleReader;
import getdata.ManualDataStrategy;
import model.display.Display;
import model.display.DisplayBuilder;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.doAnswer;

@ExtendWith(MockitoExtension.class)
public class ManualDataStrategyTest {

   @Mock
   ConsoleReader<DisplayBuilder> dataReader;

   @Test
    void shouldReturnOneDisplay() {

       DisplayBuilder displayBuilder = new DisplayBuilder();

       doAnswer(invocation -> {
          DisplayBuilder b = invocation.getArgument(0);
          b.setDiagonal(13.6);
          b.setModel("Apple MacBook Air M5");
          b.setRefreshRate(60);
          return null;
       }).when(dataReader).readData(displayBuilder);

       ManualDataStrategy<Display, DisplayBuilder> strategy = new ManualDataStrategy<>(displayBuilder, dataReader, 1);

       List<Display> result = strategy.getData();

       assertEquals(1, result.size());
       assertEquals(13.6, result.getFirst().getDiagonal());
       assertEquals(60, result.getFirst().getRefreshRate());
       assertEquals("Apple MacBook Air M5", result.getFirst().getModel());
   }

   @Test
   void shouldReturnMultiDisplay() {

      DisplayBuilder displayBuilder = new DisplayBuilder();

      doAnswer(invocation -> {
         DisplayBuilder b1 = invocation.getArgument(0);
         DisplayBuilder b2 = invocation.getArgument(0);
         b1.setDiagonal(13.6);
         b1.setModel("Apple MacBook Air M5");
         b1.setRefreshRate(60);

         b2.setDiagonal(13.6);
         b2.setModel("Apple MacBook Air M5");
         b2.setRefreshRate(60);

         return null;
      }).when(dataReader).readData(displayBuilder);

      ManualDataStrategy<Display, DisplayBuilder> strategy = new ManualDataStrategy<>(displayBuilder, dataReader, 2);

      List<Display> result = strategy.getData();

      assertEquals(2, result.size());
   }

   @Test
   void shouldReturnZeroDisplay() {

      DisplayBuilder displayBuilder = new DisplayBuilder();

      ManualDataStrategy<Display, DisplayBuilder> strategy = new ManualDataStrategy<>(displayBuilder, dataReader, 0);

      List<Display> result = strategy.getData();

      assertEquals(0, result.size());
   }
}
