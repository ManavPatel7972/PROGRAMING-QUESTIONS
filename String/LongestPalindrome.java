import java.util.HashMap;

public class LongestPalindrome {
    public static void main(String[] args) {
        System.out.println("Res = " + longestPalindrome("abccccdd"));
    }

    public static int longestPalindrome(String s) {

        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int cnt = 0;
        boolean oddFound = false;

        for (int i : map.values()) {

            if (i % 2 == 0) {
                cnt += i;
            } else {
                cnt += i - 1;
                oddFound = true;
            }
        }

        if (oddFound) {
            cnt++;
        }

        return cnt;
    }
}
