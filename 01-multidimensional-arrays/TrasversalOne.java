
import java.util.Arrays;

public class TrasversalOne {

    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12}
        };

        int[] result = spiralOrder(matrix);
        System.out.println(Arrays.toString(result));
    }

    static int[] spiralOrder(int[][] matrix) {

        int[] result = new int[matrix.length * matrix[0].length];
        int indexR = 0;

        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {

            // Move right
            for (int j = left; j <= right; j++) {
                result[indexR++] = matrix[top][j];
            }
            top++;

            // Move down
            for (int i = top; i <= bottom; i++) {
                result[indexR++] = matrix[i][right];
            }
            right--;

            // Move left
            if (top <= bottom) {
                for (int j = right; j >= left; j--) {
                    result[indexR++] = matrix[bottom][j];
                }
                bottom--;
            }

            // Move up
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    result[indexR++] = matrix[i][left];
                }
                left++;
            }
        }

        return result;
    }
}
