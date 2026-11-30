import getdata.RandomDataStrategy;
import model.display.Director;
import model.display.Display;
import model.display.DisplayBuilder;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.function.Consumer;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RandomDataStrategyTest {



    @Test
    void shouldReturnOneDisplay(){
        DisplayBuilder displayBuilder = new DisplayBuilder();
        Director director = new Director();

        Consumer<DisplayBuilder> consumer = director::constructTest1;
        RandomDataStrategy<Display, DisplayBuilder> randomDataStrategy = new RandomDataStrategy<>(displayBuilder, consumer, 1);

        List<Display> result = randomDataStrategy.getData();

        assertEquals(1, result.size());
        assertEquals(13.6, result.getFirst().getDiagonal());
        assertEquals(60, result.getFirst().getRefreshRate());
        assertEquals("Apple MacBook Air M5", result.getFirst().getModel());
    }

    @Test
    void shouldReturnMultiDisplay(){
        DisplayBuilder displayBuilder = new DisplayBuilder();
        Director director = new Director();

        int[] counter = {0};
        Consumer<DisplayBuilder> consumer = db -> {
            counter[0]++;

            if(counter[0] == 1){
                director.constructTest1(db);
            } else {
                director.constructTest3(db);
            }
        } ;
        RandomDataStrategy<Display, DisplayBuilder> randomDataStrategy = new RandomDataStrategy<>(displayBuilder, consumer, 2);

        List<Display> result = randomDataStrategy.getData();

        assertEquals(2, result.size());
        assertEquals(13.6, result.getFirst().getDiagonal());
        assertEquals(60, result.getFirst().getRefreshRate());
        assertEquals("Apple MacBook Air M5", result.getFirst().getModel());

        assertEquals(16.0, result.get(1).getDiagonal());
        assertEquals(60, result.get(1).getRefreshRate());
        assertEquals("HONOR MagicBook X16 AMD 2025", result.get(1).getModel());

    }

    @Test
    void shouldReturnZeroDisplay(){
        DisplayBuilder displayBuilder = new DisplayBuilder();
        Director director = new Director();

        Consumer<DisplayBuilder> consumer = director::constructTest1;
        RandomDataStrategy<Display, DisplayBuilder> randomDataStrategy = new RandomDataStrategy<>(displayBuilder, consumer, 0);

        List<Display> result = randomDataStrategy.getData();

        assertEquals(0, result.size());
    }

}

