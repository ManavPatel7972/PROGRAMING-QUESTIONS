public class CountSubstringsWithKFrequencyCharacters_I {
    public static void main(String[] args) {

       String s = "abacb";
       int k = 2

       System.out.println("Res = " + numberOfSubstrings(s, k));
    }

    public static int numberOfSubstrings(String s, int k) {

        int n = s.length();
        int res = 0;

        for (int i = 0; i < n; i++) {

            int[] fre = new int[26];

            for (int j = i; j < n; j++) {

                fre[s.charAt(j) - 'a']++;

                if (fre[s.charAt(j) - 'a'] >= k) {
                    res += (n - j);
                    break;
                }
            }
        }

        return res;
    }
}
