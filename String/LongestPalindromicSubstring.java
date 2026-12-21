package String;

public class LongestPalindromicSubstring {

    // time complexity of this solution is O(n^3) and space complexity is O(1)
    public static void main(String[] args) {

        String s = "babad";

        System.out.println("Ans = " + longestPalindrome(s));
    }

    public static String longestPalindrome(String s) {

        String ans = "";
        int n = s.length();

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j <= n; j++) {
                String subString = s.substring(i, j);
                if (isPalindrome(subString) && subString.length() > ans.length()) {
                    ans = subString;
                }
            }
        }
        return ans;
    }

    public static boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }

    // other solution
    public String longestPalindrome(String s) {
        int n = s.length();
        String best = "";
        for (int i = 0; i < n; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = i; j < n; j++) {
                sb.append(s.charAt(j));
                String curr = sb.toString();
                if (best.length() < curr.length() && isPalinderom(curr)) {
                    best = curr;
                }
            }
        }
        return best;
    }

    private boolean isPalinderom(String s) {
        int i = 0;
        int j = s.length() - 1;
        while (i < j) {
            if (s.charAt(i) == s.charAt(j)) {
                i++;
                j--;
            } else {
                return false;
            }
        }
        return true;
    }
    
}