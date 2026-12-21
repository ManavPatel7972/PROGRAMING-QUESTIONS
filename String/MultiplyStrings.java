package String;

public class MultiplyStrings {
    public static void main(String[] args) {

        String s1 = "123";
        String s2 = "456";

        System.out.println("Ams = " + multiply(s1, s2));
    }

    public static String multiply(String s1, String s2) {

        int m = s1.length();
        int n = s2.length();

        if (s1.equals("0") || s2.equals("0")) {
            return "0";
        }

        int[] arr = new int[n + m];

        for (int i = m - 1; i >= 0; i--) {

            for (int j = n - 1; j >= 0; j--) {

                int d1 = s1.charAt(i) - '0';
                int d2 = s2.charAt(j) - '0';

                int prod = d1 * d2;
                int sum = prod + arr[i + j + 1];

                arr[i + j + 1] = sum % 10;
                arr[i + j] = arr[i + j] + sum / 10;
            }
        }

        StringBuilder sb = new StringBuilder();

        for (int i : arr) {
            if (sb.length() == 0 && i == 0) {
                continue;
            }

            sb.append(i);
        }

        return sb.toString();
    }

}
