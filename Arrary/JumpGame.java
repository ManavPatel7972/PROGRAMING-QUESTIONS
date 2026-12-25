public class JumpGame {

    public static void main(String[] args) {
        int[] arr = { 2, 3, 1, 1, 4 };
        System.out.println("Ams = " + canReach(arr));
    }

    public static boolean canReach(int[] arr) {
        int n = arr.length;
        int max = 0;

        for (int i = 0; i < n; i++) {

            if (i > max) {
                return false;
            }

            max = Math.max(max, arr[i] + i);
        }

        return true;
    }

    // ! using dp

    public static boolean canReachDP(int[] arr) {

        int n = arr.length;

        boolean[] dp = new boolean[n];

        dp[0] = true;

        for (int i = 0; i < n; i++) {

            if (dp[i]) {

                for (int j = 1; j <= arr[i]; j++) {
                    if (i + j < n) {
                        dp[i + j] = true;
                    }
                }
            }
        }

        return dp[n - 1];
    }
}