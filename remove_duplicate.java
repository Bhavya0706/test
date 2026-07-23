import java.util.Arrays;

public class remove_duplicate {
    public static void main(String[] args) {
        int[] arr = {2,2,2,2,3,3,3,3,1,1,1,1,4,4,4,4};
        removeduplicate(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void removeduplicate(int[] arr){
        int k =0;
        int i =1 ;
        
    while( i<arr.length){
        if(arr[k] == arr[i]){
            i++;
        }else{
            k++;
            arr[k] = arr[i];
            i++;
        }

    }

    }
}
