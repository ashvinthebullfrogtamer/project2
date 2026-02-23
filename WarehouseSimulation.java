
/**
 * 
 */
public class WarehouseSimulation implements SimulationInterface {
	
    private Order[] incoming;
    
    private MyPriorityQueue<Order> queue = new MyPriorityQueue<>(new OrderComparator());
    
    private MyStack<Order> returns = new MyStack<>();
    
    private int time = 0, shipped = 0, arrived = 0, late = 0;
/**
 * 
 * @param orders
 */
    public WarehouseSimulation(Order[] orders) {
    	this.incoming = orders;
    	}
  	
	/**
	 * 
	 */
    public boolean isFinished() {
    	return arrived == incoming.length && queue.isEmpty(); 
    	}
    public int getCurrentMinute() {
    	return time;
    	}
    
    public int getTotalArrived() { 
    	return arrived; 
    }
    public int getTotalShipped() { 
    	return shipped;
    	}
    public int getTotalLate() {
    	return late;
    	}
    
    /**
     * 
     */
    public void tick() {
       
        if (arrived < incoming.length) {
        	
            Order placeholder = incoming[arrived++];
            
            placeholder.setArrivalMinute(time);
            
            queue.enqueue(placeholder);
        }


        if (!queue.isEmpty()) {
            Order placeholder = queue.dequeue();
            
            shipped++;
            
            if (time > placeholder.getDeadlineMinute()) {
            	
                late++;
                returns.push(placeholder);
            }
        }
        time++;
    }

}