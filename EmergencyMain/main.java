package EmergencyMain;

import java.util.ArrayList;
import EmergencyResponseCenter.Emergency;

public class main {
    private ArrayList<Emergency> heap;

    public main() {
        heap = new ArrayList<>();
    }

    public void insert(Emergency e) {
        heap.add(e);
        bubbleUp(heap.size() - 1);
    }

    public Emergency peek() {
        if (heap.isEmpty()) return null;
        return heap.get(0);
    }

    public Emergency extractMin() {
        if (heap.isEmpty()) return null;
        Emergency min = heap.get(0);
        Emergency last = heap.remove(heap.size() - 1);
        if (!heap.isEmpty()) {
            heap.set(0, last);
            bubbleDown(0);
        }
        return min;
    }

    private void bubbleUp(int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (heap.get(i).getpriority() < heap.get(parent).getpriority()) {
                swap(i, parent);
                i = parent;
            } else break;
        }
    }

    private void bubbleDown(int i) {
        int left, right, smallest;
        while (true) {
            left = 2 * i + 1;
            right = 2 * i + 2;
            smallest = i;

            if (left < heap.size() && heap.get(left).getpriority() < heap.get(smallest).getpriority()) {
                smallest = left;
            }
            if (right < heap.size() && heap.get(right).getpriority() < heap.get(smallest).getpriority()) {
                smallest = right;
            }
            if (smallest != i) {
                swap(i, smallest);
                i = smallest;
            } else break;
        }
    }

    private void swap(int i, int j) {
        Emergency temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public void display() {
        if (heap.isEmpty()) {
            System.out.println("No cases in the system.");
            return;
        }
        System.out.print("Current Cases: ");
        for (Emergency e : heap) {
            System.out.print(e + " ");
        }
        System.out.println();
    }
}