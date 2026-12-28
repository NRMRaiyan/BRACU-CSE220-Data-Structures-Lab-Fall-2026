public class Task06 {
    private String[] taskNames;
    private int[] priorities;
    private int size;
    private int capacity;

    public Task06(int capacity) {

        this.capacity = capacity;

        taskNames = new String[capacity + 1];
        priorities = new int[capacity + 1];

        size = 0;
    }

    // Insert task and priority
    public void insert(String name, int priority) {

        if (size >= capacity) {
            System.out.println("Heap is full");
            return;
        }

        size++;

        taskNames[size] = name;
        priorities[size] = priority;

        heapifyUp(size);
    }

    // Extract highest priority task
    public String extractMax() {

        if (size == 0) {
            return null;
        }

        String maxTask = taskNames[1];

        taskNames[1] = taskNames[size];
        priorities[1] = priorities[size];

        taskNames[size] = null;
        priorities[size] = 0;

        size--;

        if (size > 0) {
            heapifyDown(1);
        }

        return maxTask;
    }

    // Move upward
    private void heapifyUp(int index) {

        while (index > 1) {

            int parent = index / 2;

            if (priorities[parent] < priorities[index]) {

                swap(parent, index);

                index = parent;
            }
            else {
                break;
            }
        }
    }

    // Move downward
    private void heapifyDown(int index) {

        while (index * 2 <= size) {

            int left = index * 2;
            int right = index * 2 + 1;

            int largest = left;

            if (right <= size &&
                priorities[right] > priorities[left]) {

                largest = right;
            }

            if (priorities[index] < priorities[largest]) {

                swap(index, largest);

                index = largest;
            }
            else {
                break;
            }
        }
    }

    // Swap both task name and priority
    private void swap(int i, int j) {

        String tempName = taskNames[i];
        taskNames[i] = taskNames[j];
        taskNames[j] = tempName;

        int tempPriority = priorities[i];
        priorities[i] = priorities[j];
        priorities[j] = tempPriority;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // Process all tasks
    public static String[] schedule(
        String[] task_names,
        int[] priorities
    ) {

        Task06 h = new Task06(task_names.length);

        // Insert all tasks
        for (int i = 0; i < task_names.length; i++) {
            h.insert(task_names[i], priorities[i]);
        }

        String[] result = new String[task_names.length];

        // Extract tasks in priority order
        for (int i = 0; i < result.length; i++) {
            result[i] = h.extractMax();
        }

        return result;
    }
}
