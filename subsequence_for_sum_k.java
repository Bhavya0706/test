
import java.util.ArrayList;

// find a subsequencs which has sum k 

public class subsequence_for_sum_k {
    public static void main(String[] args) {
        int[] arr = {1,2,1,1};
        int k = 3;
        ArrayList<Integer> list = new ArrayList<>();
        subsequences(0,arr,0,k,list);
        
    }
    static void subsequences(int index,int[] arr,int sum,int target,ArrayList<Integer> list) {
        if(index >= arr.length){
            if(sum == target){
                System.out.println(list);
            }
            return;
        }
        list.add(arr[index]);
        subsequences(index+1,arr,sum+arr[index],target,list);
        list.remove(Integer.valueOf(arr[index]));
        subsequences(index +1 , arr, sum, target, list);
    }
}