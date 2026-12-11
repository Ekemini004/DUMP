
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QueueTest {

    @Test
    public void test_ThatWhenQueue_isCreated_Queue_IsEmpty() {
        Queue myQueue = new Queue();
        assertTrue(myQueue.isEmpty());
    }

    @Test
    public void test_that_WhenI_enqueueOne_Element_QueueIs_NotEmpty() {
        Queue myQueue = new Queue();
        myQueue.enqueue(2);
        assertFalse(myQueue.isEmpty());
    }

    @Test
    public void test_that_WhenI_enqueueTwo_Elements_QueueIs_NotEmpty() {
        Queue myQueue = new Queue();
        myQueue.enqueue(2);
        myQueue.enqueue(4);
        assertFalse(myQueue.isEmpty());
    }

    @Test
    public void test_that_WhenI_enqueueThree_Elements_QueueIs_NotEmpty() {
        Queue myQueue = new Queue();
        myQueue.enqueue(2);
        myQueue.enqueue(4);
        myQueue.enqueue(6);
        assertFalse(myQueue.isEmpty());
    }

    @Test
    public void test_that_WhenI_enqueueFive_Elements_QueueIs_NotEmpty() {
        Queue myQueue = new Queue();
        myQueue.enqueue(2);
        myQueue.enqueue(4);
        myQueue.enqueue(6);
        myQueue.enqueue(8);
        myQueue.enqueue(10);
        assertFalse(myQueue.isEmpty());
    }

    // PEEK TESTS

    @Test
    public void test_that_WhenI_peek_QueueReturnsFirstElement() {
        Queue myQueue = new Queue();
        myQueue.enqueue(2);
        assertEquals(2, myQueue.peek());
    }

    @Test
    public void test_that_WhenI_enqueueTwoElements_AndPeek_QueueReturnsFirstElement() {
        Queue myQueue = new Queue();
        myQueue.enqueue(2);
        myQueue.enqueue(4);
        assertEquals(2, myQueue.peek());
    }

    @Test
    public void test_that_WhenI_enqueueThreeElements_AndPeek_QueueReturnsFirstElement() {
        Queue myQueue = new Queue();
        myQueue.enqueue(2);
        myQueue.enqueue(4);
        myQueue.enqueue(6);
        assertEquals(2, myQueue.peek());
    }

    @Test
    public void test_that_WhenI_peek_QueueDoesNotBecomeEmpty() {
        Queue myQueue = new Queue();
        myQueue.enqueue(2);
        myQueue.peek();
        assertFalse(myQueue.isEmpty());
    }

    @Test
    public void test_that_WhenI_peekTwice_QueueReturnsSameElement() {
        Queue myQueue = new Queue();
        myQueue.enqueue(2);
        myQueue.enqueue(4);
        assertEquals(2, myQueue.peek());
        assertEquals(2, myQueue.peek());
    }

    // DEQUEUE TESTS

    @Test
    public void test_that_WhenI_dequeue_QueueReturnsFirstElement() {
        Queue myQueue = new Queue();
        myQueue.enqueue(2);
        assertEquals(2, myQueue.dequeue());
    }

    @Test
    public void test_that_WhenI_dequeue_QueueRemovesFirstElement() {
        Queue myQueue = new Queue();
        myQueue.enqueue(2);
        myQueue.enqueue(4);
        myQueue.dequeue();
        assertEquals(4, myQueue.peek());
    }

    @Test
    public void test_that_WhenI_dequeueOneElement_QueueBecomesEmpty() {
        Queue myQueue = new Queue();
        myQueue.enqueue(2);
        myQueue.dequeue();
        assertTrue(myQueue.isEmpty());
    }

    @Test
    public void test_that_WhenI_dequeueOneOfTwoElements_QueueIsNotEmpty() {
        Queue myQueue = new Queue();
        myQueue.enqueue(2);
        myQueue.enqueue(4);
        myQueue.dequeue();
        assertFalse(myQueue.isEmpty());
    }

    @Test
    public void test_that_WhenI_dequeueTwice_QueueReturnsElementsInInsertionOrder() {
        Queue myQueue = new Queue();
        myQueue.enqueue(2);
        myQueue.enqueue(4);
        assertEquals(2, myQueue.dequeue());
        assertEquals(4, myQueue.dequeue());
    }

}
