
class Level30K{

	public static void main(String[] args){
		int[][] matrix = {
			{1,2,3},
			{4,5,6}
		};
		int[][] result = transpose(matrix);
		
		for(int i=0; i<result.length; i++){
			for(int j=0; j<result[0].length; j++){
				System.out.print(result[i][j]);
			}
            System.out.println();
		}
	}

	static int[][] transpose(int[][] matrix ){
		int row = matrix[0].length;
		int col = matrix.length;
		int[][] result = new int[row][col];
		for(int i=0; i<row; i++){
			for(int j=0; j<col; j++){
				result[i][j]=matrix[j][i];
			}
		}
		return  result;
	}


}
