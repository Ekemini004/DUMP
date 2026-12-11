
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LinkedListTest {

    @Test
    void newLinkedListShouldBeEmpty() {
        LinkedList list = new LinkedList();

        assertTrue(list.isEmpty());
    }

    @Test
    void shouldAddFirstNode() {
        LinkedList list = new LinkedList();

        list.add("once");

        assertEquals("once", list.getFirst());
    }

    @Test
    void shouldAddMultipleNodesInOrder() {
        LinkedList list = new LinkedList();

        list.add("once");
        list.add("upon");
        list.add("a");
        list.add("time");

        assertEquals("once", list.get(0));
        assertEquals("upon", list.get(1));
        assertEquals("a", list.get(2));
        assertEquals("time", list.get(3));
    }

    @Test
    void shouldReturnCorrectSize() {
        LinkedList list = new LinkedList();

        list.add("once");
        list.add("upon");
        list.add("a");

        assertEquals(3, list.size());
    }

    @Test
    void shouldRemoveFirstNode() {
        LinkedList list = new LinkedList();

        list.add("once");
        list.add("upon");

        list.removeFirst();

        assertEquals("upon", list.getFirst());
        assertEquals(1, list.size());
    }
}
