public class task04 {

    //Task 4
    public static int [] tasks(int [] task, int number){
        MinHeap hMin = new MinHeap(number);

        for(int i = 0; i < number; i++){
            hMin.insert(0);
        }

        for(int i = 0; i < task.length; i++){
            int minLoad = hMin.extractMin();
            int newLoad = minLoad + task[i];
            hMin.insert(newLoad);
        }

        return hMin.getHeapArray();
    }


    // TASK 5
    public static int[] topKLargest(int[] nums, int k) {

        MaxHeap h = new MaxHeap(nums.length);

        // Insert all elements
        for (int i = 0; i < nums.length; i++) {
            h.insert(nums[i]);
        }

        // Create result array
        int[] result = new int[k];

        // Extract maximum k times
        for (int i = 0; i < k; i++) {
            result[i] = h.extractMax();
        }

        return result;
    }

}
