
import java.util.Arrays;
import java.util.HashSet;

public class longest_conseques_sequence {
    //{4,101,1,2,3,100,102,6}
    //1. consequtive subsequence = {100,101,102}  length = 3;
    //2. consequtive subsequence  = {1,2,3,4} length = 4;
    // ans => longest => 4
    public static void main(String[] args) {
       int[] nums = {4,101,1,2,3,100,102,6,7};
       solution1(nums.clone()); //O(nlogn)
       solution1(nums.clone()); // O(n) space ; O(n)
    }
    static void solution1(int[] nums){
        Arrays.sort(nums);
        int count = 1;
        int lastele = nums[0];
        int longest = 0;
        for(int i=1; i<nums.length; i++){
            if(nums[i] != lastele){
                if(nums[i] == lastele+1){
                    count++;
                    longest = Math.max(count, longest);
                   
                }else {
          count = 1;
                }
            }
        
lastele = nums[i];
           
        }
        System.out.println(longest);
    }


    static void solution2(int[] arr){
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < arr.length; i++) {
            set.add(arr[i]);
        }
        int longest = 1;

        for (int i =0; i <arr.length;  i++) {
            int count = 1;
            if(!set.contains(arr[i]-1)){
                int x = arr[i];
                while(set.contains(x+1)){
                             count++;
                             longest = Math.max(count, longest);
                             x++;
                }
            }
        }
        System.out.println(longest);
}


}
