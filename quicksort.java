import java.util.Arrays;

public class quicksort {
    public static void main(String[] args) {
        int[] arr = {3,5,1,6,2,7,2,5};
        quicksort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));

    }
    static void quicksort(int[] arr, int low, int high){
        if(low>=high){
            return;
        }
        int pivot = low;
        int i = low+1;
        int j = high;
        while(i<=j){
            while( i<=high && arr[pivot]>=arr[i]){
                i++;
            }
            while( j >= low &&  arr[pivot]<arr[j]){
                j--;
            }
           if(i<j){
            swap(arr,i,j);
            i++;
            j--;
           } 
        }
       swap(arr,pivot,j);
        quicksort(arr, low, j-1);
        quicksort(arr, j+1, high);



    }
    static void swap(int[] arr,int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
