import java.util.Arrays;

public class next_permutation {
    public static void main(String[] args) {
        int[] arr = {5,4,3,2,1};
        int n = arr.length;
        int index = -1;
        for(int i=n-2; i>=0; i--){
 if(arr[i] < arr[i+1]){
index = i;
break;
 } 
}

if(index == -1){// means that is last permutation
reverse(arr, 0, n-1);
System.out.println(Arrays.toString(arr));
return;
}

    for(int i = n-1; i>index; i--){
        if(arr[i]>arr[index]){
          
         swap(arr, i, index);
         break;
        }
    }
    int i = index+1;
    int j = n-1;
    while(i<=j){
        swap(arr,i,j);
        i++;
        j--;
    }

    System.out.println(Arrays.toString(arr));
    }
    static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static void reverse(int []arr,int i,int j){
 while(i<=j){
    swap(arr, i, j);
    i++;
    j--;
 }
    }
}
