package MiniHeap;
import java.util.ArrayList;
import java.util.List;
import EmergencyResponseCenter.Emergency;

public class MeanHeap implements interminiheap{
	
	private List<Emergency> heap = new ArrayList<>();
	
	public int size() {
		return heap.size();
	}
	
	public boolean isEmpty() {
		return heap.size() == 0;
		
	}
	public void insert(Emergency a) {
		heap.add(a);
		bubbleUp(heap.size() -1);
	}
	private void bubbleUp(int i) {
		
	}

	public Emergency peek() {
		
		if (heap.isEmpty());{
			return null;
		
	}
		
	}

	@Override
	public Emergency extractMin() {
		return null;
	}

	public void display() {
	}
	
}