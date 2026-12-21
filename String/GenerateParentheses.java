import java.util.ArrayList;
import java.util.List;

public class GenerateParentheses {
    public static void main(String[] args) {
        System.out.println(generateParenthesis(3));
    }

    public static List<String> generateParenthesis(int n) {

        List<String> res = new ArrayList<>();

        helper(res, "", 0, 0, n);

        return res;
    }

    public static void helper(List<String> res, String curr, int open, int close, int n) {

        if (curr.length() == 2 * n) {
            res.add(curr);
            return;
        }

        if (open < n) {
            helper(res, curr + "(", open + 1, close, n);
        }

        if (close < open) {
            helper(res, curr + ")", open, close + 1, n);
        }
    }
}
