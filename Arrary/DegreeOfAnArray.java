import java.util.HashMap;

public class DegreeOfAnArray {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 2, 3, 1 };
        System.out.println("Ans = " + findShortestSubArray(arr));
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

}
