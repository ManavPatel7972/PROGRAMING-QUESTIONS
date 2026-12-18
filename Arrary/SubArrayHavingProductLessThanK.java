public class SubArrayHavingProductLessThanK {

    // ! public static void main(String[] args) {
    // int[] arr = { 1, 9, 2, 8, 6, 4, 3 };
    // int k = 100;

    // int cnt = 0;

    // for (int i = 0; i < arr.length; i++) {

    // int prod = 1;

    // for (int j = i; j < arr.length; j++) {

    // prod = prod * arr[j];

    // if (prod < k) {
    // cnt++;
    // }
    // }
    // }

    // System.out.println("Ans = " + cnt);
    // }

    public static void main(String[] args) {

        int[] arr = { 1, 2, 3, 4 };
        int k = 10;
        int n = arr.length;

        long prod = 1;
        int cnt = 0;
        int start = 0;
        int end = 0;

        while (end < n) {

            prod = prod * arr[end];

            while (start <= end && prod >= k) {
                prod = prod / arr[start];
                start++;
            }

            cnt = cnt + (end - start + 1);
            end++;

        }

        System.out.println("Res = " + cnt);
    }
}