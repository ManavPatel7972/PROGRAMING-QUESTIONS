import java.util.Arrays;
import java.util.HashMap;

public class DegreeOfAnArray {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 2, 3, 1 };
        System.out.println("Ans = " + findShortestSubArrayOptimal(arr));
    }

    public static int findShortestSubArray(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i : nums) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        int maxFre = 0;

        for (int f : map.values()) {
            maxFre = Math.max(maxFre, f);
        }

        int ans = Integer.MAX_VALUE;

        for (int key : map.keySet()) {

            if (map.get(key) == maxFre) {

                int left = 0;
                int right = nums.length - 1;

                while (left <= right) {

                    if (nums[left] == key) {
                        break;
                    }

                    left++;
                }

                while (left < right) {

                    if (nums[right] == key) {
                        break;
                    }

                    right--;
                }

                ans = Math.min(ans, right - left + 1);
            }
        }

        return ans;
    }

    public static int findShortestSubArrayOptimal(int[] arr) {

        int[] fre = new int[50000];
        int[] first = new int[50000];
        int[] last = new int[50000];

        Arrays.fill(first, -1);

        int degree = 0;

        int minLength = arr.length;

        for (int i = 0; i < arr.length; i++) {

            int num = arr[i];

            if (first[num] == -1) {
                first[num] = i;
            }

            last[num] = i;
            fre[num]++;

            degree = Math.max(degree, fre[num]);
        }

        for (int i : arr) {

            if (fre[i] == degree) {
                minLength = Math.min(minLength, last[i] - first[i] + 1);
            }
        }

        return minLength;

    }

}
