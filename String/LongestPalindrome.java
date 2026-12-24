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

    public static int longestPalindromeArray(String s) {

        int[] arr = new int[52];
        int n = s.length();

        for (int i = 0; i < n; i++) {

            char ch = s.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                arr[ch - 'a']++;
            } else if (ch >= 'A' && ch <= 'Z') {
                arr[ch - 'A' + 26]++;
            }
        }

        int cnt = 0;
        boolean oddFound = false;
        for (int i : arr) {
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
