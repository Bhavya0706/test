import java.util.Arrays;

public class  allover{
    public static void main(String[] args) {
        int[] arr = {3,1,-2,-5,2,-4};
        int i=0; int j=0;
        while(j<arr.length){
            j = i+1;
            if(i % 2 == 0){
if(arr[i]>0){
    i++;
}else{
while(arr[j]<0){
    j++;
}
swap(arr, i, j);
}
     }else{
        if(arr[i]<0){
            i++;
        }else{
        while(arr[j]>0){
            j++;
        }
        swap(arr, i, j);
        }
            }
        }
        System.out.println(Arrays.toString(arr));
    }
    static void swap(int[] arr,int i,int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

    }
}