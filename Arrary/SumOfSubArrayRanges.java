public class SumOfSubArrayRanges {

    // time complexity of this solution is O(n^3) and space complexity is O(1)

    public static void main(String[] args) {

        int[] arr = { 4, -2, -3, 4, 1 };
        int n = arr.length;
        long sum = 0;
        long partialSum;

        for (int i = 0; i < n; i++) {

            for (int j = i; j < n; j++) {

                partialSum = maxMinArr(arr, i, j);

                sum += partialSum;

                partialSum = 0;
            }
        }

        System.out.println("Sum = " + sum);

    }

    public static long maxMinArr(int[] arr, int start, int end) {

        long max = Long.MIN_VALUE;
        long min = Long.MAX_VALUE;

        for (int i = start; i <= end; i++) {

            if (arr[i] < min) {
                min = arr[i];
            }

            if (arr[i] > max) {
                max = arr[i];
            }
        }

        return (long) (max - min);
    }

    // optimal
    public long subArrayRanges(int[] arr) {
        long sum = 0;
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            int min = arr[i];
            int max = arr[i];

            for (int j = i; j < n; j++) {
                min = Math.min(min, arr[j]);
                max = Math.max(max, arr[j]);
                sum += (max - min);
            }
        }

        return sum;
    }

}
