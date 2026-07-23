
import java.util.*;
public class three_sum {
    // arr[i]+arr[j]+arr[k] = 0;
    // 
    public static void main(String[] args) {
        int[] arr = {-1,0,1,2,-1,-4};
        solution1(arr); // good 
        solution2(arr);// best ,optimal,easy
      

    }


static void solution1(int arr[]){
    int n = arr.length;
    HashSet<List<Integer>> list = new HashSet<>();
   

    for(int i =0; i<n; i++){
        HashSet<Integer> set = new HashSet<>();
        for(int j = i+1; j<n; j++){
          
            int third = -(arr[i]+arr[j]);
            if(!set.contains(third)){
                set.add(arr[j]);
            }else{
              
        List<Integer> temp = Arrays.asList(arr[i],arr[j],third);
        Collections.sort(temp);
        list.add(temp);
            }

        }
    }

    System.out.println(list);
}

static void solution2(int[] nums){
    int n = nums.length;
    Arrays.sort(nums);
    HashSet<List<Integer>> set = new HashSet<>();
    for(int i=0; i<n; i++){
        if(i>0 && nums[i] == nums[i-1]) continue;
        int j = i+1;
        int k = n-1;

        while(j<k){
            int sum = nums[i] + nums[j] + nums[k];
            if(sum > 0){
                k--;
            }else if(sum<0){
                  j++;  
            }else{
                List<Integer> temp = Arrays.asList(nums[i],nums[j],nums[k]);
                set.add(temp);

               k--;
               j++;
               while(j<k && nums[k] == nums[k+1]) k--;
               while(j<k && nums[j] == nums[j-1]) j++;
            }
        }
    }
    System.out.println(set);
}


}
