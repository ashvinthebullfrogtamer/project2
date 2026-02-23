
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.NoSuchElementException;

public class MyStackStudentTest {

    @Test
    public void testStackOperations() {
        MyStack<String> stack = new MyStack<>();
        
        stack.push("A");
        
        stack.push("B");
        
        assertEquals("B", stack.pop());
        
        assertEquals(1, stack.size());
        
        assertEquals("A", stack.peek());
        
    }

    @Test
    public void testCapacityGrowth() {
    	
        MyStack<Integer> stack = new MyStack<>();
        
        for (int i = 0; i < 11; i++) {
            stack.push(i);
        }
        assertEquals(11, stack.size());
        
        assertEquals(10, stack.peek());
    }
}