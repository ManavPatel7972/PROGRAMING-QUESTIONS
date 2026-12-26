public class SingleNumber_II {
    public static void main(String[] args) {
        int[] arr = { 0, 1, 0, 1, 0, 1, 99 };
        System.out.println("Ans = " + singleNumber(arr));
    }

    public static int singleNumber(int[] arr) {

        int n = arr.length;
        bubbleSort(arr);

        for (int i = 0; i < n - 2; i = i + 3) {

            if (arr[i] != arr[i + 1] || arr[i] != arr[i + 2]) {
                return arr[i];
            }
        }

        return arr[n - 1];
    }

    public static void bubbleSort(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}
