
import java.util.*;

/**
 * 
 */
public class Order {
    private String id;
    private int arrival;
    private int deadline;
/**
 * 
 * @param id
 * @param deadline
 */
    public Order(String id, int deadline) {
        this.id = id;
        this.deadline = deadline;
    }
/**
 * 
 * @return
 */
    public String getId() {
    	return id;
    	}
    /**
     * 
     * @return
     */
    public int getDeadlineMinute() {
    	return deadline;
    	}
    /**
     * 
     * @return
     */
    public int getArrivalMinute() {
    	return arrival;
    	}
    /**
     * 
     * @param minute
     */
    public void setArrivalMinute(int minute) { 
    	this.arrival = minute; 
    	}
}