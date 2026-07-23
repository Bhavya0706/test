
import java.util.ArrayList;

public class powerset_using_recursion {
    public static void main(String[] args) {
        int[] arr = {3,1,2};
       ArrayList<Integer> list = new ArrayList<>();
        powerset(0,list,arr);
            }
        
            private static void powerset(int i, ArrayList<Integer> list,int[] arr) {
               if(i >= 3){
                System.out.println(list);
                return;
               }
               list.add(arr[i]);
               powerset(i+1, list, arr);
               list.remove(Integer.valueOf(arr[i]));
               powerset(i+1, list, arr);
               
            }
}
