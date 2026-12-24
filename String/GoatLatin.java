import java.util.Arrays;

public class GoatLatin {
    public static void main(String[] args) {

        System.out.println("Ans =  " + toGoatLatin("I speak Goat Latin"));
    }

    public static String toGoatLatin(String sentence) {

        StringBuilder sb = new StringBuilder();

        String[] arr = sentence.split(" ");
        int n = arr.length;
        int idx = 0;

        String a = "a";

        for (String s : arr) {

            StringBuilder curr = new StringBuilder(s);

            char ch = s.charAt(0);

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I'
                    || ch == 'O' || ch == 'U') {

                sb.append(s);
                sb.append("ma");
                sb.append(a);

                a += "a";

                if (idx != n - 1) {

                    sb.append(" ");
                }
            }

            else {
                curr.deleteCharAt(0);
                sb.append(curr);
                sb.append(ch);

                sb.append("ma");
                sb.append(a);
                a += "a";

                if (idx != n - 1) {

                    sb.append(" ");
                }
            }

            idx++;
        }

        return sb.toString();
    }
}