public class MinimumWindowSubstring {

    public static void main(String[] args) {

    }

    public String minWindow(String s, String p) {
        if (s.length() < p.length() || p.length() == 0) {
            return "";
        }

        int[] need = new int[128];

        for (char ch : p.toCharArray()) {
            need[ch]++;
        }

        int left = 0;
        int matched = 0;
        int minLen = Integer.MAX_VALUE;
        int startIdx = 0;

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            if (need[ch] > 0) {
                matched++;
            }

            need[ch]--;

            while (matched == p.length()) {

                int windowLen = right - left + 1;

                if (windowLen < minLen) {
                    minLen = windowLen;
                    startIdx = left;
                }

                char leftChar = s.charAt(left);

                need[leftChar]++;

                if (need[leftChar] > 0) {
                    matched--;
                }

                left++;
            }

        }

        if (minLen == Integer.MAX_VALUE) {
            return "";
        }

        return s.substring(startIdx, startIdx + minLen);
    }
}
