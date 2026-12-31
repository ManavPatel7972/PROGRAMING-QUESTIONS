import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class FindTheDifferenceOfTwoArrays {
    public static void main(String[] args) {

        int[] arr1 = { 1, 2, 3 };
        int[] arr2 = { 2, 4, 6 };

        System.out.println("Res = " + findDifference(arr1, arr2).toString());
    }

    public static List<List<Integer>> findDifference(int[] arr1, int[] arr2) {

        List<List<Integer>> res = new ArrayList<>();
        Set<Integer> s1 = new HashSet<>();
        Set<Integer> s2 = new HashSet<>();

        for (int i : arr1) {
            s1.add(i);
        }

        for (int i : arr2) {
            s2.add(i);
        }

        ArrayList<Integer> l1 = new ArrayList<>();
        ArrayList<Integer> l2 = new ArrayList<>();

        for (int i : s1) {
            if (!s2.contains(i)) {
                l1.add(i);
            }
        }

        res.add(l1);

        for (int i : s2) {
            if (!s1.contains(i)) {
                l2.add(i);
            }
        }

        res.add(l2);

        return res;
    }
}