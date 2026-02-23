
import java.util.NoSuchElementException;
/**
 * 
 * @param <T>
 */
public class MyStack<T> implements StackADT<T> {
    
    private T[] stuff = (T[]) new Object[10];
    private int size = 0;

    public void push(T item) {
     
        if (item == null) {
            throw new IllegalArgumentException("Cannot push noting");
        }
        
      
        if (size >= MAX_CAPACITY) {
            throw new IllegalStateException("Stack is full");
        }
        
       
        if (size == stuff.length) {
            sizeChange();
        }
        
  
        stuff[size] = item;
        size = size + 1;
    }
/**
 * 
 */
    public T pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        
     
        size = size - 1;
        T item = stuff[size];
        
       
        stuff[size] = null; 
        
        return item;
    }
/**
 * 
 */
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
       
        return stuff[size - 1];
    }

    public boolean isEmpty() { 
        return size == 0; 
    }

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
    
    /**
 
     */
}