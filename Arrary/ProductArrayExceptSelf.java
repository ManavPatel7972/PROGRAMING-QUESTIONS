public class ProductArrayExceptSelf {
    public static void main(String[] args) {

    }

    public int[] productExceptSelf(int[] arr) {
        int n = arr.length;
        int[] prefixProduct = new int[n];
        int[] suffixProduct = new int[n];

        int[] res = new int[n];

        prefixProduct[0] = 1;
        for (int i = 1; i < n; i++) {
            prefixProduct[i] = arr[i - 1] * prefixProduct[i - 1];
        }

        suffixProduct[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            suffixProduct[i] = arr[i + 1] * suffixProduct[i + 1];
        }

        for (int i = 0; i < n; i++) {
            res[i] = suffixProduct[i] * prefixProduct[i];
        }

        return res;

    }
}