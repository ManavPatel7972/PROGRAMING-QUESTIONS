package String;

import java.util.Stack;

public class CountAndSay {
    public static void main(String[] args) {

    }

    public String countAndSay(int n) {
        Stack<String> st = new Stack<>();

        st.push("1");

        for (int i = 2; i <= n; i++) {

            String prev = st.pop();
            String compressed = compress(prev);
            st.push(compressed);
        }

        return st.pop();
    }

    public static String compress(String s) {

        int n = s.length();
        int i = 0;
        StringBuilder res = new StringBuilder();

        while (i < n) {

            char ch = s.charAt(i);
            int count = 1;

            while (i < n - 1 && (s.charAt(i + 1) == ch)) {
                count++;
                i++;
            }

            String t = String.valueOf(count) + ch;
            res.append(t);
            i++;
        }

        return res.toString();
    }

}
