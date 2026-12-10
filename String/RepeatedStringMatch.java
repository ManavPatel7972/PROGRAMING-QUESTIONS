public class RepeatedStringMatch {

    public static void main(String[] args) {

    }

    public int repeatedStringMatch(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        String res = "";
        int cnt = 0;

        while (res.length() < m) {
            res += s1;
            cnt++;
        }

        if (res.contains(s2)) {
            return cnt;
        }

        res += s1;
        cnt++;

        if (res.contains(s2)) {
            return cnt;
        }

        return -1;
    }
}