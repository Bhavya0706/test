
import java.util.ArrayList;
import java.util.List;

public class powersset {
    public static void main(String[] args) {
       int[] arr = {1,3,5};
     
       List<List<Integer>> ans = new ArrayList<>();
       for(int i=0; i< (1<<3); i++){
        List<Integer> list = new ArrayList<>();
        for(int j=0; j<3; j++){
                 if((i & (1<<j)) != 0){
                             list.add(arr[j]);
                 }
        }
ans.add(list);
       }
       System.out.println(ans);
    }
}
