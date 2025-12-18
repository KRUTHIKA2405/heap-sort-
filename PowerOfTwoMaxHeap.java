import java.util.ArrayList;
import java.util.Collections;
import java.util.NoSuchElementException;

public class PowerOfTwoMaxHeap {
    private final ArrayList<Integer> heap;
    private final int childCountExponent;
    private final int numChildren;

    /**
     * Constructor for the Power of Two Max Heap.
     * @param childCountExponent The 'x' in 2^x, determining the number of children per node.
     */
    public PowerOfTwoMaxHeap(int childCountExponent) {
        if (childCountExponent < 0) {
            throw new IllegalArgumentException("Exponent must be non-negative");
        }
        this.childCountExponent = childCountExponent;
        this.numChildren = 1 << childCountExponent; // Efficiently calculate 2^x
        this.heap = new ArrayList<>();
    }

    /**
     * Inserts a new value into the heap.
     * Complexity: O(log_{numChildren} n)
     */
    public void insert(int value) {
        heap.add(value);
        siftUp(heap.size() - 1);
    }

    /**
     * Removes and returns the maximum value (root) of the heap.
     * Complexity: O(numChildren * log_{numChildren} n)
     */
    public int popMax() {
        if (heap.isEmpty()) {
            throw new NoSuchElementException("Heap is empty");
        }

        int maxValue = heap.get(0);
        int lastValue = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, lastValue);
            siftDown(0);
        }

        return maxValue;
    }

    private void siftUp(int index) {
        int value = heap.get(index);
        while (index > 0) {
            int parentIndex = (index - 1) >> childCountExponent; // Bit-shift instead of division
            if (value <= heap.get(parentIndex)) {
                break;
            }
            heap.set(index, heap.get(parentIndex));
            index = parentIndex;
        }
        heap.set(index, value);
    }

    private void siftDown(int index) {
        int value = heap.get(index);
        int size = heap.size();

        while (true) {
            int maxChildIndex = findMaxChild(index, size);
            if (maxChildIndex == -1 || heap.get(maxChildIndex) <= value) {
                break;
            }
            heap.set(index, heap.get(maxChildIndex));
            index = maxChildIndex;
        }
        heap.set(index, value);
    }

    private int findMaxChild(int index, int size) {
        int firstChild = (index << childCountExponent) + 1; // Bit-shift instead of multiplication
        if (firstChild >= size) {
            return -1;
        }

        int lastChild = Math.min(firstChild + numChildren, size);
        int maxChildIndex = firstChild;
        int maxValue = heap.get(firstChild);

        for (int i = firstChild + 1; i < lastChild; i++) {
            int currentVal = heap.get(i);
            if (currentVal > maxValue) {
                maxValue = currentVal;
                maxChildIndex = i;
            }
        }
        return maxChildIndex;
    }
}