import java.util.Arrays;

public class DIStringMatch {
    public static void main(String[] args) {
        String s = "IDID";
        System.out.println("Ans = " + Arrays.toString(diStringMatch(s)));
    }

    public static int[] diStringMatch(String s) {

        int iCount = 0;
        int dCount = s.length();

        int[] arr = new int[s.length() + 1];
        int idx = 0;

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (ch == 'I') {
                arr[idx++] = iCount;
                iCount++;
            } else {
                arr[idx++] = dCount;
                dCount--;
            }
        }

        arr[idx] = iCount;
        return arr;

    }

    public int[] diStringMatchOptimal(String s) {

        int iCount = 0;
        int dCount = s.length();

        int[] arr = new int[s.length() + 1];

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == 'I') {
                arr[i] = iCount++;
            } else {
                arr[i] = dCount--;
            }
        }

        arr[s.length()] = iCount;
        return arr;

    }
}
