public class ReshapeTheMatrix {
    public static void main(String[] args) {
        int[][] mat = { { 1, 2, 3 }, { 3, 4, 6 } };
        int r = 3;
        int c = 2;
        int[][] res = matrixReshape(mat, r, c);

        System.out.println("Original");
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[0].length; j++) {

                System.out.print(mat[i][j] + " ");
            }

            System.out.println();
        }

        System.out.println("Reshape");
        for (int i = 0; i < res.length; i++) {
            for (int j = 0; j < res[0].length; j++) {

                System.out.print(res[i][j] + " ");
            }

            System.out.println();
        }
    }

    public static int[][] matrixReshape(int[][] mat, int r, int c) {

        int n = mat.length;
        int m = mat[0].length;

        if (n * m != r * c) {
            return mat;
        }

        int[][] res = new int[r][c];

        int index = 0;

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < m; j++) {

                res[index / c][index % c] = mat[i][j];
                index++;
            }
        }

        return res;
    }

}
