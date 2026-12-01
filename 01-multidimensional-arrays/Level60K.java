




public class Level60K{
    public static void main(String[] args){
        int[][] schedule = {
            {8,7,8,6},
            {6, 8, 5, 8},
            {7, 6, 8, 7}
        };
        int[][] result = transformSchedule(schedule);
        
        for(int i=0; i<result.length; i++){
            for(int j=0; j<result[0].length; j++){
                System.out.print(result[i][j]+", ");
            }
            System.out.println();
        }
    }

    static int[][] transformSchedule(int[][] schedule) {
        int[][] result = new int [schedule[0].length][schedule.length+1];
        int suma =0;
        for(int i=0; i<result.length; i++){
            for(int j=0; j<result[0].length-1; j++){
                result[i][j] = schedule[j][i];
                suma += result[i][j];
            }
            result[i][result[0].length-1] = suma;
            suma = 0;
        }
        return result;
    }
}
