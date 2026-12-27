import java.util.ArrayList;
import java.util.List;

public class Permutation {
    public static void main(String[] args) {

        int[] arr = { 1, 2, 3 };
        List<List<Integer>> li = permute(arr);

        System.out.println(li);
    }

    public static List<List<Integer>> permute(int[] nums) {

        List<List<Integer>> res = new ArrayList<>();

        String s = "";

        for (int num : nums) {
            s += num;
        }

        helper(s, res, "");

        return res;
    }

    public static void helper(String s, List<List<Integer>> res, String curr) {

        if (curr.length() == s.length()) {

            List<Integer> temp = new ArrayList<>();

            for (char ch : curr.toCharArray()) {
                temp.add(ch - '0');
            }

            res.add(temp);
            return;
        }

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (curr.indexOf(ch) == -1) {

                curr += ch;

                helper(s, res, curr);

                curr = curr.substring(0, curr.length() - 1);
            }
        }
    }
}

// ! Second -------------------------

// public List<List<Integer>> permute(int[] nums) {
// List<List<Integer>> res = new ArrayList<>();
// boolean[] vis = new boolean[nums.length];

// helper(res, nums, new ArrayList<>(), vis);

// return res;
// }

// public void helper(List<List<Integer>> res, int[] nums, List<Integer> curr,
// boolean[] vis) {

// if (curr.size() == nums.length) {
// res.add(new ArrayList<>(curr));
// return;
// }

// for (int i = 0; i < nums.length; i++) {

// if (!vis[i]) {

// curr.add(nums[i]);
// vis[i] = true;

// helper(res, nums, curr, vis);

// curr.remove(curr.size() - 1);
// vis[i] = false;
// }
// }
// }

// ! third

public List<List<Integer>> permute(int[] nums) {
    List<List<Integer>> result = new ArrayList<>();

    backtrack(nums, new ArrayList<>(), result);

    return result;
}

public void backtrack(int[] nums,
        List<Integer> current,
        List<List<Integer>> result) {

    if (current.size() == nums.length) {
        result.add(new ArrayList<>(current));
        return;
    }

    for (int num : nums) {

        if (current.contains(num)) {
            continue;
        }

        current.add(num);

        backtrack(nums, current, result);

        current.remove(current.size() - 1);
    }
}
