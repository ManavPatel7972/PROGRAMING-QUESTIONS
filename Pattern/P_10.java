public class P_10 {
    public static void main(String[] args) {
        int n = 5;

        for (int i = 0; i < n; i++) {

            int bit;

            if (i % 2 == 0) {
                bit = 1;
            } else {
                bit = 0;
            }

            for (int j = 0; j <= i; j++) {
                System.out.print(bit + " ");
                bit = (bit == 0 ? 1 : 0);
            }

            System.out.println();
        }
    }
}
