import java.util.Arrays;

public class AssignCookie {
    public static void main(String[] args) {

    }

    public int findContentChildren(int[] g, int[] s) {

        int gCount = g.length;
        int sCount = s.length;

        if (sCount == 0) {
            return 0;
        }

        Arrays.sort(g);
        Arrays.sort(s);

        int maxCount = 0;
        int gIdx = gCount - 1;
        int sIdx = sCount - 1;

        while (gIdx >= 0 && sIdx >= 0) {
            if (s[sIdx] >= g[gIdx]) {
                maxCount++;
                sIdx--;
                gIdx--;
            } else {
                gIdx--;
            }
        }

        return maxCount;
    }
}
