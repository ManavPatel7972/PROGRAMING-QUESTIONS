import java.util.HashSet;
import java.util.Set;

public class DistributeCandies {
    public static void main(String[] args) {
        int[] candyType = { 1, 1, 2, 2, 3, 3 };

        System.out.println("Ans = " + distributeCandies(candyType));
    }

    public static int distributeCandies(int[] candyType) {

        Set<Integer> set = new HashSet<>();

        for (int i : candyType) {
            set.add(i);
        }

        int size = set.size();
        int maximumCanEat = candyType.length / 2;

        return size >= maximumCanEat ? maximumCanEat : size;
        // return Math.min(maximumCanEat, size);
    }
}
