import java.util.ArrayList;

public class FindAllNumberDisappearedInAnArray {
    public static void main(String[] args) {

    }

    public List<Integer> findDisappearedNumbers(int[] arr) {

        int n = arr.length;
        boolean[] seen = new boolean[n + 1];

        for (int i : arr) {
            seen[i] = true;
        }

        ArrayList<Integer> li = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            if (!seen[i]) {
                li.add(i);
            }
        }

        return li;
    }

}