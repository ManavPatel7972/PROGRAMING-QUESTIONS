public class P_14 {
    public static void main(String[] args) {

        int n = 5;

        for (int i = 0; i < n; i++) {

            // stars
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }

            // space
            for (int space = 0; space < ((2 * n) - (2 * i + 1) - 1); space++) {
                System.out.print(" ");
            }

            // stars
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        for (int i = n - 2; i >= 0; i--) {
            // stars
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }

            // space
            for (int space = 0; space < ((2 * n) - (2 * i + 1) - 1); space++) {
                System.out.print(" ");
            }

            // stars
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}
