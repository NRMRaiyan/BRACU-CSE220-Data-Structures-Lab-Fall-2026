import java.util.Arrays;

public class TaskTester {
    public static void main(String[] args) {

        String[] task_names = {"Email", "Meeting", "Code Review", "Lunch", "Debug"};
        int[] priorities = {2, 5, 3, 1, 4};

        String[] result = Task06.schedule(task_names, priorities);

        System.out.println(Arrays.toString(result));
    }
}
