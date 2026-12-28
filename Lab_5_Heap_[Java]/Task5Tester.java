import java.util.Arrays;

public class Task5Tester {
    public static void main(String[] args) {

        int[] nums = {4, 10, 2, 8, 6, 7};
        int k = 3;

        int[] result = task04.topKLargest(nums, k);

        System.out.println(Arrays.toString(result));
    }
}