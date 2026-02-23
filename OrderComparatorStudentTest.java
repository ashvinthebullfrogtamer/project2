
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class OrderComparatorStudentTest {

    @Test
    public void testCompareLogic() {
    	
        OrderComparator comp = new OrderComparator();
        
        Order first = new Order("First", 5);
        
        first.setArrivalMinute(1);
        
        Order second = new Order("Second", 5);
        
        second.setArrivalMinute(2);
        
  
        assertTrue(comp.compare(first, second) < 0);
    }
}