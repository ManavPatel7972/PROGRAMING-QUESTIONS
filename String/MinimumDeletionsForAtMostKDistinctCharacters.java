import java.util.ArrayList;
import java.util.HashMap;

public class MinimumDeletionsForAtMostKDistinctCharacters {
    public static void main(String[] args) {

        String s = "yyyzz";
        int k = 1;

        System.out.println("Ans = " + minimumDeletion(s, k));
    }

    public static int minimumDeletion(String s, int k) {

        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        if (map.size() <= k) {
            return 0;
        }

        ArrayList<Integer> li = new ArrayList<>(map.values());

        Collections.sort(li);

        int deletion = 0;
        int removeCount = map.size() - k;

        for (int i = 0; i < removeCount; i++) {
            deletion += li.get(i);
        }

        return removeCount;

    }
}
