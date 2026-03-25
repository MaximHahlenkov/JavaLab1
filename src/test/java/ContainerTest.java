import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ContainerTest {
    @Test
    void testOperations() {
        Container list = new Container();
        list.add(10);
        list.add(20);
        list.add(30);

        assertEquals(3, list.size());
        assertEquals(20, list.get(1));

        list.remove(1); // удаляем 20
        assertEquals(2, list.size());
        assertEquals(30, list.get(1));
    }
}