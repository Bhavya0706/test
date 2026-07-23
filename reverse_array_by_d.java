import java.util.Arrays;

public class reverse_array_by_d {
    public static void main(String[] args) {
        // [1,2,3,4,5,6,7]  d = 3; 3 left rotation
        // 1 2 3 -> 3 2 1  // 4,5,6,7 -> 7,6,5,4  =>   4,5,6,7,1,2,3
        // reverse 0 to d-1 than reverse d to n-1 then reverse whole array
        int arr[] = {1,2,3,4,5,6,7,8};
        int d = 20;
        d = d%arr.length;
        System.out.println(d);
        reverse(arr, 0, d-1);
        reverse(arr, d, arr.length-1);
        reverse(arr, 0, arr.length-1);
        System.out.println(Arrays.toString(arr));
        
    }
    static void reverse(int[] arr,int start,int end){
      while(start <= end){
        int temp = arr[start];
        arr[start] = arr[end];
        arr[end] = temp;
        start++;
        end--;

      }

    }
}
        