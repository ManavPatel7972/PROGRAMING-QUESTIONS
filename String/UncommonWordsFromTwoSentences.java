import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UncommonWordsFromTwoSentences {
    public static void main(String[] args) {
        String s1 = "this apple is sweet";
        String s2 = "this apple is sour";

        System.out.println(Arrays.toString(uncommonFromSentences(s1, s2)));

    }

    public static String[] uncommonFromSentences(String s1, String s2) {

        HashMap<String, Integer> map = new HashMap<>();

        for (String i : s1.split(" ")) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }

        for (String j : s2.split(" ")) {
            map.put(j, map.getOrDefault(j, 0) + 1);
        }

        List<String> li = new ArrayList<>();

        for (Map.Entry<String, Integer> entry : map.entrySet()) {

            if (entry.getValue() == 1) {
                li.add(entry.getKey());
            }
        }

        return li.toArray(new String[0]);
    }
}
