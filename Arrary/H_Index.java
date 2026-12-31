public class H_Index {
    public static void main(String[] args) {

        int[] arr = { 3, 0, 6, 1, 5 };

        System.out.println("Ans = " + hIndex(arr));
    }

    public static int hIndex(int[] arr) {

        quickSort(arr);

        for (int i = 0; i < arr.length; i++) {

            int h = arr.length - i;

            if (arr[i] >= h) {
                return h;
            }
        }

        return 0;
    }

    public static void quickSort(int[] arr) {
        helperQuickSort(arr, 0, arr.length - 1);
    }

    public static void helperQuickSort(int[] arr, int low, int high) {

        if (low < high) {
            int pivot = partition(arr, low, high);
            helperQuickSort(arr, low, pivot - 1);
            helperQuickSort(arr, pivot + 1, high);
        }
    }

    public static int partition(int[] arr, int low, int high) {
        int pivotEle = arr[low];
        int i = low;
        int j = high;

        while (i < j) {

            while (i <= high && arr[i] <= pivotEle) {
                i++;
            }

            while (j >= low && arr[j] > pivotEle) {
                j--;
            }

            if (i < j) {
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }

        int temp = arr[low];
        arr[low] = arr[j];
        arr[j] = temp;

        return j;
    }

}
