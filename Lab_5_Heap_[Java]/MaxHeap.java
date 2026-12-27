public class MaxHeap {
    
    private Integer [] heap;
    private int size;
    private int capacity;

    public MaxHeap(int capacity){
        this.capacity = capacity;
        this.heap = new Integer[capacity + 1];
        this.size = 0;
    }

    public void insert(int value){
        if (size >= capacity) {
            System.out.println("Heap is full");
            return;
        }

        size++;
        heap[size] = value;

        heapifyUp(size);
    }

    public Integer extractMax(){
        if (size == 0) {
            return null;
        }

        Integer maxInteger = heap[1];

        heap[1] = heap[size];
        heap[size] = null;
        size--;

        if (size > 0) {
            heapifyDown(1);
        }

        return maxInteger;
    }

    public Integer peek(){
        if (size == 0) {
            return null;
        }

        return heap[1];
    }

    private void heapifyUp(int index){
        while (index > 1) {
            int parent = index / 2;

            if (heap[parent] < heap[index]) {
                int temp = heap[parent];
                heap[parent] = heap[index];
                heap[index] = temp;

                index = parent;
            }else{
                break;
            }
        }
    }

    private void heapifyDown(int index){
        while (index * 2 <= size) {
            int leftIndex = index * 2;
            int rightIndex = index * 2 + 1;

            int largestIndex = leftIndex;

            if (rightIndex <= size && heap[rightIndex] > heap[leftIndex]) {
                largestIndex = rightIndex;
            }

            if (heap[index] < heap[largestIndex]) {
                int temp = heap[index];
                heap[index] = heap[largestIndex];
                heap[largestIndex] = temp;

                index = largestIndex;
            }else{
                break;
            }
        }
    }

    public boolean isEmpty(){
        if (size == 0) {
            return true;
        }

        return false;
    }
}
