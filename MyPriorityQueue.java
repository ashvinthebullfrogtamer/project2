import java.util.Comparator;
import java.util.NoSuchElementException;
/**
 * 
 * @param <T>
 */
public class MyPriorityQueue<T> implements PriorityQueueADT<T> {
    private T[] stuff = (T[]) new Object[10];
    private int size = 0;
    private Comparator<T> comp;
/**
 * 
 * @param comp
 */
    public MyPriorityQueue(Comparator<T> comp) {
        this.comp = comp;
    }
/**
 * 
 */
    public void enqueue(T item) {
      
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        
        
        if (size >= MAX_CAPACITY) {
            throw new IllegalStateException("Queue is at max capacity");
        }

     
        if (size == stuff.length) {
            sizeChange();
        }

      
        int i = size;
        
        
        while (i > 0 && comp.compare(item, stuff[i - 1]) < 0) 
        
        {
        	stuff[i] = stuff[i - 1];
            i = i - 1;
        }
        
        stuff[i] = item;
        size = size + 1;
    }
/**
 * 
 */
    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }

      
        T item = stuff[0];

     
        for (int i = 0; i < size - 1; i++) {
        	stuff[i] = stuff[i + 1];
        }

        
        size = size - 1;
        stuff[size] = null;

        return item;
    }
/**
 * 
 */
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
       
        return stuff[0];
    }
/**
 * 
 */
    public boolean isEmpty() {
        return size == 0;
    }
/**
 * 
 */
    public int size() {
        return size;
    }

    public Object[] toArray() {
        Object[] toarray = new Object[size];
        for (int i = 0; i < size; i++) {
        	toarray[i] = stuff[i];
        }
        return toarray;
    }
/**
 * 
 */
    private void sizeChange() {
    	
        int newCapacity = stuff.length * 2;
        
        if (newCapacity > MAX_CAPACITY) {
            newCapacity = MAX_CAPACITY;
        }

        T[] temp = (T[]) new Object[newCapacity];
        
        for (int i = 0; i < size; i++) {
            temp[i] = stuff[i];
        }
        
        stuff = temp;
    }
}