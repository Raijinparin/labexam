package MiniHeap;
import EmergencyResponseCenter.Emergency;

public interface interminiheap {
	
 int size();
 
 boolean isEmpty();
 
 void insert(Emergency a);
 
 Emergency peek();
 
 Emergency extractMin();
 
}
