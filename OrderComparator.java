
import java.util.Comparator;
/**
 * 
 */
public class OrderComparator implements Comparator<Order> {
	/**
	 * 
	 */
	@Override
    public int compare(Order a, Order b) {
    	
        // Deadline first
        if (a.getDeadlineMinute() != b.getDeadlineMinute()) {
            return a.getDeadlineMinute() - b.getDeadlineMinute();
        }
        // if its the same break the tie with arrival time
        return a.getArrivalMinute() - b.getArrivalMinute();
    }
}