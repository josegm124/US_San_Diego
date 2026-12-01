
public class Level90K {

    public static void main(String[] args) {

        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        transposeInPlace(matrix);
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++){
                System.out.print(matrix[i][j]);
            }
            System.out.println();
        }
    }

    static void transposeInPlace(int[][] matrix) {
        int row = matrix.length;
        int col = matrix[0].length;
        if( row != col ){ 
            System.out.println("No es n X n");
        } else {
            for (int i = 0; i < matrix.length; i++) {
                // for (int j = 0; j < matrix[0].length; j++) {
                for (int j = i + 1; j < matrix[0].length; j++) {
                    int temp = matrix[i][j];
                    matrix[i][j] = matrix[j][i];
                    matrix[j][i] = temp;
                }
            }   
        }
    }
}
