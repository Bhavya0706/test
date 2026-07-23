import java.util.ArrayList;

public class union_the_two_sorted_array_with_intersection {
    public static void main(String[] args) {
        int arr1[] = {1,1,2,3,5,6,8};
        int arr2[] = {1,2,2,3,4,5,6};
        ArrayList<Integer> list = new ArrayList<>();
        int i =0;
        int j =0;
        while(i<arr1.length && j<arr2.length){
      if(arr1[i]<=arr2[j]){
        if(list.size() == 0){
            list.add(arr1[i]);
        }

        else if(list.get(list.size()-1)!=arr1[i]){
            list.add(arr1[i]);
        }

        i++;
       
      }else{
        if(list.size() == 0){
            list.add(arr2[j]);
        }
       else if(list.size()>0 && list.get(list.size()-1)!=arr2[j]){
            list.add(arr2[j]);
        }
        j++;
      }
          
        }


      while(i<arr1.length){
        if(list.size()>0 && list.get(list.size()-1)!=arr1[i]){
            list.add(arr1[i]);
            i++;
        }else{
            i++;
        }

      }
      while(j<arr2.length){
        if(list.size()>0 && list.get(list.size()-1)!=arr2[j]){
            list.add(arr2[j]);
            j++;
           
        }else{
            j++;
        }
      }
      
       System.out.println(list);




        }
       
    
    }

