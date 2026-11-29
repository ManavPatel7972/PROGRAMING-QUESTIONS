package String;

public class NthDigit {

    public static void main(String[] args) {

    }

    public int findNthDigit(int n) {

        int number = 1;

        while (n > 0) {

            String s = String.valueOf(number);

            if (n <= s.length()) {
                return s.charAt(n - 1) - '0';
            }

            n = n - s.length();
            number++;
        }

        return -1;
    }

    // public int nthDigitMethod2(int n) {
    //     String seq = "";

    //     for (int i = 1; seq.length() < n; i++) {
    //         seq = seq + i;
    //     }

    //     return seq.charAt(n - 1) - '0';

    // }

    long digits = 1;
    long count = 9;
    long start = 1;

    // Find the digit-length group
    while (n > digits * count) {
        n -= digits * count;

        digits++;
        count *= 10;
        start *= 10;
    }

    // Find the actual number
    long number = start + (n - 1) / digits;

    // Find the digit position
    int position = (int) ((n - 1) % digits);

    String s = String.valueOf(number);

    return s.charAt(position) - '0';

}