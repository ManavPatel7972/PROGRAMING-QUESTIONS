import java.util.HashMap;

public class KthDistinctStringAnArray {
    public static void main(String[] args) {

        String[] arr = { "d", "b", "c", "b", "c", "a" };
        int k = 2;

        System.out.println("Ans = " + kthDistinct(arr, k));
    }

    public static String kthDistinct(String[] arr, int k) {

        HashMap<String, Integer> map = new HashMap<>();

        for (String s : arr) {

            map.put(s, map.getOrDefault(s, 0) + 1);
        }

        int cnt = 0;

        for (int i = 0; i < arr.length; i++) {

            String s = arr[i];
            if (map.get(s) == 1) {
                cnt++;
                if (cnt == k) {
                    return s;
                }
            }
        }

        return "";

    }
}