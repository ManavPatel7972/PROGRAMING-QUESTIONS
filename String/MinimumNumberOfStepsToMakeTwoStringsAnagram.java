import java.util.HashMap;

public class MinimumNumberOfStepsToMakeTwoStringsAnagram {

    public static void main(String[] args) {

    }

    public int minSteps(String s1, String s2) {

        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : s1.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (int i = 0; i < s2.length(); i++) {

            char ch = s2.charAt(i);

            if (map.containsKey(ch) && map.get(ch) > 0) {
                map.put(ch, map.get(ch) - 1);
            }
        }

        int count = 0;
        for (int fre : map.values()) {
            count += fre;
        }

        return count;
    }
}
