

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class WarehouseSimulationStudentTest {

    @Test
    public void testSimulationTick() {
        Order[] orders = { 
        		new Order("Order1", 0)
        		
        };
        WarehouseSimulation sim = new WarehouseSimulation(orders);
    
        sim.tick();
        assertEquals(1, sim.getTotalShipped());
        
        assertEquals(0, sim.getTotalLate());
        
        assertTrue(sim.isFinished());
    }
}