
import java.util.ArrayList;

public class permutation {
    public static void main(String[] args) {
        int[] arr = {1,2,3};
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> ds = new ArrayList<>();
        boolean[] freq = new boolean[arr.length];
        permutation_rec(ans, ds, arr, freq);
        System.out.println(ans);
        
    }
    static void permutation_rec(ArrayList<ArrayList<Integer>> ans,  ArrayList<Integer> ds,int[] arr , boolean[] freq){
            if(ds.size() == arr.length){
                ans.add(new ArrayList<>(ds));
                return;
            }
        for (int i = 0; i < arr.length; i++) {
            if(!freq[i]){
                ds.add(arr[i]);
                freq[i] = true;
                permutation_rec(ans, ds, arr, freq);
                ds.remove(ds.size()-1);
                freq[i] = false;
            }
        }

    return;

    }
}
