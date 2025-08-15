import org.junit.jupiter.api.Assertions;
import org.junit.Test;
import java.util.ArrayList;
import java.util.List;

public class MainTest {

    @Test
    public void sumListElements() {
        ArrayList<Integer> alInt = new ArrayList<>() {{
            add(12);
            add(24);
            add(36);
            add(48);
            add(12);
        }};
        Assertions.assertEquals(132, Main.sumListElements(alInt, 1));
    }

    @Test
    public void findCountOfValue() {
        ArrayList<Integer> alInt = new ArrayList<>() {{
            add(7);
            add(4);
            add(7);
            add(9);
            add(7);
        }};
        Assertions.assertEquals(3, Main.findCountOfValue(alInt, 7));
    }

    @Test
    public void countOfMaxValue() {
        ArrayList<Integer> alInt = new ArrayList<>() {{
            add(7);
            add(4);
            add(7);
            add(9);
            add(7);
        }};
        Assertions.assertEquals(1, Main.countOfMaxValue(alInt, 7));
    }

    @Test
    public void sumEvenElements() {
        ArrayList<Integer> alInt = new ArrayList<>() {{
            add(7);
            add(4);
            add(7);
            add(9);
            add(7);
        }};
        Assertions.assertEquals(30, Main.sumEvenElements(alInt));
    }

    @Test
    public void createListWithFilter() {
        List<String> list = new ArrayList<>() {{
            add("Ватикан");
            add("Будапешт");
            add("Берлин");
            add("Афины");
            add("Амстердам");
        }};
        Assertions.assertEquals("[Афины, Амстердам]", Main.createListWithFilter(list, "А").toString());
    }
}