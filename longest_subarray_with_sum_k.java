
import java.util.HashMap;

public class longest_subarray_with_sum_k {
    public static void main(String[] args) {
        int arr[] = {2,1,1,2,1,1,1,1,2,2,0,1,1,1,1,1};
        int k = 5;
        bruteforce(arr,k);//O(n^2) SC: O(1) 
        batter_than_bruteforce(arr,k);//TC: O(n) SC: O(n) // it works for negative also so for negative this is optimal
        best_optimal(arr,k);//TC: O(n) SC: O(1)  // this is only for non negative numbers
                                    
            }
      
                static void best_optimal(int[] nums, int k) {
                    int j =0;
                    int sum = 0;
                    int max = 0;
                   for(int i =0; i<nums.length; i++){
                    sum += nums[i];
                    if(sum>k){
                        while(j<= i && sum>k){
                            sum -= nums[j];
                            j++;
                        }
                     
                    }
                        if(sum == k){
                            max = Math.max(max,i-j+1);
                        } 
                   }
                 System.out.println(max);
                }
            
        
             static void batter_than_bruteforce(int[] arr, int k) {
                HashMap<Integer,Integer> map = new HashMap<>();
                map.put(0, -1);
                int max = 0;
                int sum = 0;
                for(int i =0; i<arr.length; i++){
                    sum += arr[i];
                    if(!map.containsKey(sum-k)){
                        // System.out.format("i have added %d as a key and %d as a value",sum,i);
                        // System.out.println();
                        if(!map.containsKey(sum)){ // this condition is for zeros // because of zero sum remains same and index value exchange that make minimum subarray

                            map.put(sum, i);
                        }
                    
                    }else{
                      int start =  map.get(sum-k);
                       max = Math.max(max, i-start);
                    //    System.out.println("max :  " +max);

                    }

                }
                System.out.println(max);
            }
        
        
            static void bruteforce(int[] arr, int k){
        int i =0;
       
    

        int max = 0;
        while(i<arr.length){
            int j = i;
            int sum = 0;
            int count = 0;
            while(j<arr.length && sum!=k){
                sum += arr[j];
                count++;
                if(sum > k){
                  break;
                }
                j++;
            }
            if(sum == k){
                max = Math.max(count, max);

            }
            i++;
        }
        System.out.println(max);
    }
}
