public class ZigZagConversion {
    public static void main(String[] args) {

    }

    public String convert(String s, int numRows) {

        if (numRows == 1 || numRows >= s.length()) {
            return s;
        }

        String[] row = new String[numRows];

        for (int i = 0; i < numRows; i++) {
            row[i] = "";
        }

        int currRow = 0;
        // down mean 1 and up mean -1
        int upOrDown = 1;

        for (int i = 0; i < s.length(); i++) {

            row[currRow] += s.charAt(i);

            if (currRow == 0) {
                upOrDown = 1;
            } else if (currRow == numRows - 1) {
                upOrDown = -1;
            }

            currRow += upOrDown;
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < numRows; i++) {
            sb.append(row[i]);
        }

        return sb.toString();
    }

    public String convertOptimal(String s, int numRows) {

        if (numRows == 1 || numRows >= s.length()) {
            return s;
        }

        StringBuilder[] row = new StringBuilder[numRows];

        for (int i = 0; i < numRows; i++) {
            row[i] = new StringBuilder();
        }

        int currRow = 0;
        int upOrDown = 1;

        for (int i = 0; i < s.length(); i++) {

            row[currRow].append(s.charAt(i));

            if (currRow == 0) {
                upOrDown = 1;
            } else if (currRow == numRows - 1) {
                upOrDown = -1;
            }

            currRow += upOrDown;
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < numRows; i++) {
            sb.append(row[i]);
        }

        return sb.toString();
    }
}