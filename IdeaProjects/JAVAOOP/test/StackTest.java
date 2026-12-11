
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StackTest {

    @Test
    public void test_ThatWhenSTack_isCreated_Stack_IsEmpty() {
        Stack myStack = new Stack();
        assertTrue(myStack.isEmpty());
    }

    @Test
    public void test_that_WhenI_pushOne_Element_StackIs_NotEmpty() {
        Stack myStack = new Stack();
        myStack.push(2);
        assertFalse(myStack.isEmpty());
    }

    @Test
    public void test_that_WhenI_pushTwo_Elements_StackIs_NotEmpty() {
        Stack myStack = new Stack();
        myStack.push(2);
        myStack.push(4);
        assertFalse(myStack.isEmpty());
    }

  

    @Test
    public void test_that_WhenI_peek_StackReturnsTopElement() {
        Stack myStack = new Stack();
        myStack.push(2);
        assertEquals(2, myStack.peek());
    }

    @Test
    public void test_that_WhenI_pushTwoElements_AndPeek_StackReturnsLastElement() {
        Stack myStack = new Stack();
        myStack.push(2);
        myStack.push(4);
        assertEquals(4, myStack.peek());
    }

    @Test
    public void test_that_WhenI_pushThreeElements_AndPeek_StackReturnsLastElement() {
        Stack myStack = new Stack();
        myStack.push(2);
        myStack.push(4);
        myStack.push(6);
        assertEquals(6, myStack.peek());
    }

    @Test
    public void test_that_WhenI_peek_StackDoesNotBecomeEmpty() {
        Stack myStack = new Stack();
        myStack.push(2);
        myStack.peek();
        assertFalse(myStack.isEmpty());
    }

    @Test
    public void test_that_WhenI_peekTwice_StackReturnsSameElement() {
        Stack myStack = new Stack();
        myStack.push(2);
        myStack.push(4);
        assertEquals(4, myStack.peek());
        assertEquals(4, myStack.peek());
    }



    @Test
    public void test_that_WhenI_pop_StackReturnsTopElement() {
        Stack myStack = new Stack();
        myStack.push(2);
        assertEquals(2, myStack.pop());
    }



    @Test
    public void test_that_WhenI_popOneElement_StackBecomesEmpty() {
        Stack myStack = new Stack();
        myStack.push(2);
        myStack.pop();
        assertTrue(myStack.isEmpty());
    }

    @Test
    public void test_that_WhenI_popOneOfTwoElements_StackIsNotEmpty() {
        Stack myStack = new Stack();
        myStack.push(2);
        myStack.push(4);
        myStack.pop();
        assertFalse(myStack.isEmpty());
    }

    @Test
    public void test_that_WhenI_popTwice_StackReturnsElementsInReverseOrder() {
        Stack myStack = new Stack();
        myStack.push(2);
        myStack.push(4);
        assertEquals(4, myStack.pop());
        assertEquals(2, myStack.pop());
    }

}
