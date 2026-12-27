public class MinHeap {

    private Integer[] heap;
    private int size;
    private int capacity;

    public MinHeap(int capacity) {
        this.capacity = capacity;
        this.heap = new Integer[capacity + 1]; // +1 because we are using 1-based indexing
        this.size = 0;
    }
    public void insert(int value) {
        /*
         Steps:
         1. Check if heap is full
         2. Insert at end
         3. Heapify up
        */

        // TODO: Implement insert method
        if (size >= capacity) {
            System.out.println("Heap is full");
            return;
        }

        size++;
        heap[size] = value;

        heapifyUp(size);
    }

    public Integer extractMin() {
        /*
         Steps:
         1. Handle empty heap
         2. Store root
         3. Move last element to root
         4. Reduce size
         5. Heapify down
        */
        // TODO: Implement extraction logic
        if (size == 0) {
            return null;
        }

        Integer minimum = heap[1];

        heap[1] = heap[size];
        heap[size] = null;
        size--;

        if (size > 0) {
            heapifyDown(1);
        }

        return minimum;
    }

    public Integer peek() {
         /*
         Steps:
         1. Handle empty heap
         2. Return root value
        */
       // TODO: Implement peek
       if (size == 0) {
        return null;
       }

       return heap[1];
    }

    // --------------------------
    // Heapify operations
    // --------------------------
    private void heapifyUp(int index) {
        /*
         Move element up while parent is greater
        */
        // TODO: Implement heapify up
        while (index > 1) {
            int parent = index / 2;

            if (heap[parent] > heap[index]) {
                int temp = heap[parent];
                heap[parent] = heap[index];
                heap[index] = temp;

                index = parent;
            }else{
                break;
            }
        }
    }
    private void heapifyDown(int index) {
        /*
         Move element down by comparing with children
        */
        // TODO: Implement heapify down
        while (index * 2 <= size) {
            int leftIndex = index * 2;
            int rightIndex = index * 2 + 1;
            int smallestIndex = leftIndex;

            if (rightIndex < size && heap[rightIndex] < heap[leftIndex]) {
                smallestIndex = rightIndex;
            }

            if (heap[index] > heap[smallestIndex]) {
                int temp = heap[index];
                heap[index] = heap[smallestIndex];
                heap[smallestIndex] = temp;

                index = smallestIndex;
            }else{
                break;
            }
        }
    }

    public boolean isEmpty(){
        // TODO: Implement isEmpty
        if (size == 0) {
            return true;
        }

        return false;
    }


    public static outPlaceHeapsort(int [] array){
        MinHeap hMin = new MinHeap(array.length);

        for(int i = 0; i < array.length; i++){
            hMin.insert(array[i]);
        }

        for(int i = 0; i < array.length; i++){
            array[i] = hMin.extractMin();
        }
    }

    //need to submit
    public int [] getHeapArray(){
        int [] result = new int[size];

        for(int i = 0; i <= size; i++){
            result[i - 1] = heap[i];
        }

        return result;
    }
}