public class task04 {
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
}
