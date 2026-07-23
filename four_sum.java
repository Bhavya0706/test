import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class four_sum {
    public static void main(String[] args) {
        int[] nums = {2,2,2,2,2};
        fourSum(nums, 8);
        
    }
  
    static void fourSum(int[] nums, int target) {
        int n = nums.length;
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();

        for(int i =0; i<n; i++){
            if(i>0 && nums[i] == nums[i-1]) continue;
            for(int j =i+1; j<n; j++){
                if(j>i+1 && nums[j] == nums[j-1]) continue;
                int k = j+1;
                int l = n-1;
                System.out.println(k + "" + l);
                while(k<l){
                    int sum = nums[i] + nums[j];
                    sum+=nums[k];
                    sum+=nums[l];
                    System.out.println(sum);
                    if(sum > target){
                         l--;
                    }else if(sum<target){
                      k++;
                    }else{
                        List<Integer> temp = Arrays.asList(nums[i],nums[j],nums[k],nums[l]);
                        ans.add(temp);

                              l--;
                              k++;
                              while(k<l && nums[k] == nums[k-1])k++;
                              while(k<l && nums[l] == nums[l+1])l--;
                    }
                }
            }
        }

System.out.println(ans);
    }
}

