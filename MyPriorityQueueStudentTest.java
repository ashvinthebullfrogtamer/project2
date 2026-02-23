

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MyPriorityQueueStudentTest {

    @Test
    public void testPrioritySorting() {
        MyPriorityQueue<Order> pq = new MyPriorityQueue<>(new OrderComparator());
        
        Order late = new Order("Late", 10);
        Order soon = new Order("Soon", 2);
        
        pq.enqueue(late);
        pq.enqueue(soon);
        
      
        assertEquals("Soon", pq.dequeue().getId());
    }
}