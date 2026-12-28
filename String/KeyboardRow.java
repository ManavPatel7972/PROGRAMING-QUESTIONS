import java.util.ArrayList;
import java.util.List;

public class KeyboardRow {
    public static void main(String[] args) {

    }

    public String[] findWords(String[] words) {

        List<String> res = new ArrayList<>();
        String first = "qwertyuiop";
        String second = "asdfghjkl";
        String third = "zxcvbnm";

        for (String str : words) {

            if (isPresent(str, first) || isPresent(str, second) || isPresent(str, third)) {
                res.add(str);
            }
        }

        return res.toArray(new String[0]);
    }

    public static boolean isPresent(String s, String r) {

        for (char ch : s.toCharArray()) {
            if (r.indexOf(Character.toLowerCase(ch)) == -1) {
                return false;
            }
        }

        return true;
    }
}