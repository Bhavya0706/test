
import java.util.ArrayList;

public class intersection_of_two_array {
    public static void main(String[] args) {
        int arr1[] = {1,1,2,3,5,8,55};
        int arr2[] = {1,1,3,6,55};
        ArrayList<Integer> list = new ArrayList<>();
        int i=0;
        int j =0;
        while(i<arr1.length && j<arr2.length){
            if(arr1[i] == arr2[j]){
                list.add(arr1[i]);
                i++;
                j++;
            }else{
                if(arr1[i]<arr2[j]){
                    i++;
                }else{
                    j++;
                }
            }

        }

        while(i<arr1.length){
            if(list.get(list.size()-1) != arr1[i]){
list.add(arr1[i]);
            }
            i++;
        }

        while(i<arr2.length){
            if(list.get(list.size()-1) != arr2[j]){
list.add(arr1[j]);
            }
            j++;
        }

        System.out.println(list);

    }
}
