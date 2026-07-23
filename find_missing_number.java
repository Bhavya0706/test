
import java.util.Arrays;




public class find_missing_number {
    // array of size N-1
    // in that array numbers will be from 1 to N 
    // find missing number 
    public static void main(String[] args) {
        int arr[] = {1,5,2,3,4,7,8}; 
        int N = 5;
       solution1(arr.clone()); // it modifies the array TC = O(n)
       solution2(arr); // integer may overflow TC = O(n)
       solution3(arr); // best of them TC = O(n)
        
    }
    static void solution1(int arr[]){
        int i =0;
        while(i<arr.length){
            if(arr[i] == i+1 || arr[i]>arr.length){
                i++;
            }else{
         int temp = arr[arr[i]-1];
         arr[arr[i]-1] = arr[i];
         arr[i] = temp;
            }
        }
        System.out.println(Arrays.toString(arr));
       for(int j=0; j < arr.length; j++){
        if(arr[j] != j+1){
            System.out.println(j+1);
        }

       }
    }
    static void solution2(int[] arr){
        int N = arr.length+1; // 1 to N (N-1 element)
        int sum = N * (N+1)/2; // it can be too much bigger so int may not able to store it
        int arrsum = 0;
        for(int i=0; i<arr.length; i++){
           arrsum += arr[i];

        }
  
        System.out.println(sum-arrsum);

    }
    static void solution3(int[] arr){
        // 0 ^ 0 = 0;
        // 5 ^ 5 = 0;
        // 0 ^ 5 = 5;
        int N = arr.length+1;
        int xor1 = 0;
        int xor2 = 0;
        for(int i=1; i<=N; i++){ // we can combine both loops because both are running N timess : 1 to N and 0 to N-1
            xor1 ^= i;
        }
        for(int i=0; i<arr.length; i++){
            xor2 ^= arr[i];
        }
        System.out.println(xor1 ^ xor2);
    }
}
