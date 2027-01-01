import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class SetMismatch {

    public static void main(String[] args) {
        int[] arr = { 1, 2, 2, 4 };

        System.out.println("Ans = " + Arrays.toString(findErrorNums(arr)));
    }

    public static int[] findErrorNums(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int[] arr = new int[2];
        int n = nums.length;
        int setSum = 0;

        for (int i : nums) {
            if (set.contains(i)) {
                arr[0] = i;
            } else {
                set.add(i);
                setSum += i;
            }
        }

        int oriSum = (n * (n + 1)) / 2;

        arr[1] = oriSum - setSum;

        return arr;

    }
}
