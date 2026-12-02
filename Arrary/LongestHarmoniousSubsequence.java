import java.util.HashMap;

public class LongestHarmoniousSubsequence {

    public int findLHS(int[] arr) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i : arr) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        int res = 0;
        for (int i : map.keySet()) {

            if (map.containsKey(i + 1)) {
                res = Math.max(res, map.get(i) + map.get(i + 1));
            }
        }

        return res;
    }
}