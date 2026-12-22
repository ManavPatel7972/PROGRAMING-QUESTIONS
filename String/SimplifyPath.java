import java.util.Arrays;
import java.util.Stack;

public class SimplifyPath {
    public static void main(String[] args) {
        String path = "/home/user/Documents/../Pictures";

        System.out.println(simplifyPath(path));
    }

    public static String simplifyPath(String path) {

        Stack<String> st = new Stack<>();

        String[] folders = path.split("/");

        for (String folder : folders) {

            if (folder.equals("") || folder.equals(".")) {
                continue;
            }

            else if (folder.equals("..")) {
                if (!st.isEmpty()) {
                    st.pop();
                }
            } else {
                st.push(folder);
            }

        }

        StringBuilder sb = new StringBuilder();

        for (String folder : st) {
            sb.append("/");
            sb.append(folder);
        }

        if (sb.length() == 0) {
            return "/";
        }

        return sb.toString();
    }

}
