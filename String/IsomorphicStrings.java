import java.util.HashMap;
import java.util.Map;

public class IsomorphicStrings {
    public static void main(String[] args) {

    }

    public boolean isIsomorphic(String s1, String s2) {

        boolean isIsomorphic = true;

        Map<Character, Character> map = new HashMap<>();

        for (int i = 0; i < s1.length(); i++) {

            if (map.containsKey(s1.charAt(i))) {

                if (!(map.get(s1.charAt(i)).equals(s2.charAt(i)))) {
                    isIsomorphic = false;
                    break;
                }
            }

            else {
                if (!map.containsKey(s1.charAt(i))) {

                    // key is not preset but before we check particular s2.char is not mapped to any
                    // key if mapped so return false;
                    if (map.containsValue(s2.charAt(i))) {
                        isIsomorphic = false;
                        break;
                    }
                }

                map.put(s1.charAt(i), s2.charAt(i));
            }

        }

        return isIsomorphic;
    }
}