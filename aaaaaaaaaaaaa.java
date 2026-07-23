public class aaaaaaaaaaaaa {
    // some general static functions
    public static void main(String[] args) {
        
    }
    static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static void reverse(int []arr,int i,int j){
 while(i<=j){
    swap(arr, i, j);
    i++;
    j--;
 }
    }  
}
