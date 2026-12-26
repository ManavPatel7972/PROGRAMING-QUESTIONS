public class JumpGame_II {
    public static void main(String[] args) {

        int[] arr = { 2, 3, 1, 1, 4 };
        System.out.println("Ans = " + jump(arr));
    }

    public static int jump(int[] arr) {
        int n = arr.length;
        int max = 0;
        int curr = 0;
        int jump = 0;

        for (int i = 0; i < n - 1; i++) {
            max = Math.max(max, arr[i] + i);

            if (curr == i) {
                jump++;
                curr = max;
            }
        }

        return jump;
    }
}
