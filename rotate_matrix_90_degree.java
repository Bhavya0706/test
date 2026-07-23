import java.util.Arrays;

public class rotate_matrix_90_degree {
    public static void main(String[] args) {
        int[][] arr = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 16}
        };
        // solution 1 -> brute force -> make new matrix and fill element one by one


        //solution 2-> transpose the matrix (col -> row) than reverse the rows
int n = arr.length ;

// convert every columns in row 
        for(int i=0; i<=n-2; i++){
            for(int j= i+1; j<=n-1; j++){
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;
            }
          
        }
    
        // reverse the rows
        for(int i=0; i<n; i++){
            for(int j =0; j<n/2; j++){
                int temp = arr[i][j];
                arr[i][j] = arr[i][n-j-1];
                arr[i][n-j-1] = temp;

            }
        }

        System.out.println(Arrays.deepToString(arr));
    }
}
