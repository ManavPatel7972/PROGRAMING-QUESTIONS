package String;

public class LongestSubstringWithAtLeastKRepeatingCharacters {

    public static void main(String[] args) {

    }

    public int longestSubstring(String s, int k) {
        int ans = 0;

        for (int i = 1; i <= 26; i++) {

            int[] freq = new int[26];

            int left = 0;
            int uniqueCount = 0;
            int countAtLeastK = 0;

            for (int right = 0; right < s.length(); right++) {

                char ch = s.charAt(right);

                if (freq[ch - 'a'] == 0) {
                    uniqueCount++;
                }

                freq[ch - 'a']++;

                if (freq[ch - 'a'] == k) {
                    countAtLeastK++;
                }

                while (uniqueCount > i) {

                    char leftChar = s.charAt(left);

                    if (freq[leftChar - 'a'] == k) {
                        countAtLeastK--;
                    }

                    freq[leftChar - 'a']--;

                    if (freq[leftChar - 'a'] == 0) {
                        uniqueCount--;
                    }

                    left++;
                }

                if (uniqueCount == countAtLeastK) {

                    ans = Math.max(ans, right - left + 1);
                }
            }
        }

        return ans;
    }

}