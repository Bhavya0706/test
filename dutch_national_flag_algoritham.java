import java.util.Arrays;

public class dutch_national_flag_algoritham {
    // sort the array which contains 0,1,2 less than in O(n) time complexity
    public static void main(String[] args) {
        
        int[] arr = {2,1,0,0};
        solution1(arr.clone());
         solution2(arr.clone()); // dutch national flag algorithm
         System.out.println(Arrays.toString(arr));
    }

static void solution2(int[] arr){
    /* 3 pointers will be there low ,mid,high
     all zeros will be from 0 to low-1
     all one's will be from low to mid-1
     mid to high unsorted part
     high to end of the array all two's
     
     1. firstly arr[0] will be low and mid mid is start of the unsorted array,arr[n] will bw high
     2.check arr[mid]
     3.if 0 swap with low and -> low++ and mid++
     4.if 1 than just mid++
     5.if 2 than swap with arr[high] and high--*/
     int low =0;
     int mid =0;
     int high = arr.length-1;
     while(mid<=high){
        if(arr[mid] == 0){
            swap(arr, low, mid);
            low++;
            mid++;
            
        }else if(arr[mid] == 1){
            mid++;
        }else{
            swap(arr, mid, high);
            high--;
        }
     }
     System.out.println(Arrays.toString(arr));
   
}
static void swap(int[]arr , int i, int j){
int temp = arr[i];
arr[i] = arr[j];
arr[j] = temp;

}

    static void solution1(int[] arr){
        int[] count = new int[3];
      
        for(int i=0; i<arr.length; i++){
               if(arr[i] == 0){
                count[0]++;
               }else if(arr[i] == 1){
                count[1]++;
               }else{
                count[2]++;
               }
        }
        for(int i=0; i<count[0]; i++){
            arr[i] = 0;
        }
        for(int i=count[0]; i<count[0]+count[1]; i++){
            arr[i] = 1;
        }
        for(int i=count[0]+count[1]; i<arr.length; i++){
            arr[i] = 2;
        }
        System.out.println(Arrays.toString(arr));
    }


}
