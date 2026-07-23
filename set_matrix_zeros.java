import java.util.Arrays;

public class set_matrix_zeros {
    // in this problem we have a metrix which has only 0s and 1s 
    // if we found any 0 mark its row and col to 0
    public static void main(String[] args) {
        int[][] arr = {
            {1, 0, 1, 1},
            {1, 1, 1, 1},
            {1, 1, 1, 1},
            {1, 1, 0, 1}
        };

        solution1(arr);
    }
    static void solution1(int[][] arr){
        
        int row[] = new int[arr.length];
        int col[] = new int[4];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                      if(arr[i][j]==0){
                        row[i] = 1;
                        col[j] = 1;
                      }
                
            }
            
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                    if(row[i] == 1 || col[j] == 1){
                        arr[i][j] = 0;
                    }
                
            }
            
        }

      System.out.println(Arrays.deepToString(arr));

    }


    static void solution2() {
        
    }
}
