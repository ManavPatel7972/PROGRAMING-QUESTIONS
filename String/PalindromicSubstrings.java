import java.util.ArrayList;
import java.util.List;

public class PalindromicSubstrings {
    public static void main(String[] args) {

        String s = "abc";

        List<String> li = new ArrayList<>();

        for (int i = 0; i < s.length(); i++) {

            for (int j = i; j < s.length(); j++) {
                String sub = s.substring(i, j + 1);
                li.add(sub);
            }
        }

        int cnt = 0;

        for (String str : li) {

            if (isPalindrome(str)) {
                cnt++;
            }
        }

        System.out.println("Res = " + cnt);
    }

    public static boolean isPalindrome(String s) {
        for (int i = 0; i <= s.length() / 2; i++) {

            if (s.charAt(i) != s.charAt(s.length() - i - 1)) {
                return false;
            }
        }

        return true;
    }
}
