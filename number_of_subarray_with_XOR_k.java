
import java.util.HashMap;

public class number_of_subarray_with_XOR_k {
    // we will save the x-or from the starting till current going loop
    // if we are at element i and from 0 to i total xor is BH.
    // to have K we should have a someone whi have a xop value X(variable);
    // X^ K == BH
    //X == BH^k;
    // so while going n each element we will check in our list that dors we have any X ,
    // if we get than count++;
   // this is for storing sub array not this problm // now we have a sub array with X and Sub array with k which start directly after ending of subarray with xor X.

    public static void main(String[] args) {
        int[] nums = {4,2,2,4,6};
        int n = nums.length;
        int k = 6;
        
        HashMap<Integer,Integer> map = new HashMap<>();
        int BH = 0;
        int count = 0;
        map.put(0, 1);
        for(int i =0; i<n; i++){
            BH ^= nums[i];
            if(map.containsKey(BH^k)){
                
               count += map.getOrDefault(BH^k, 0);
            }
            map.put(BH, map.getOrDefault(BH, 0)+1);
          
        }
        System.out.println(count);
    }
}
