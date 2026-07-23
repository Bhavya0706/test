import java.util.Arrays;

public class mergesort {
    public static void main(String[] args) {
        int[] arr = {3,5,1,6,2,7,2,5,8,7,9,6,4,2,3,6,8,9,7,5,8,6,21,3,5,9,5,3,5,9,6};
        mergesort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));

    }

    static void mergesort(int[] arr,int law,int high){
        int mid = law + (high-law)/2;
        if(law >= high){ return; };
        mergesort(arr, law, mid);
        mergesort(arr, mid+1, high);
        merge(arr,law,mid,high);
    }
    static void merge(int[] arr, int law, int mid , int high) {
        int first = law;
        int second = mid + 1;
        int[] temp = new int[arr.length];
        int i =law;
        while(first <= mid  && second <= high){
            if(arr[first] <= arr[second]){
                temp[i] = arr[first];
                 first++;

            }else{
                  temp[i] = arr[second];
                  second++;
            }
            i++;
        }
        while(first <= mid){
            temp[i] = arr[first];
            i++;
            first++;
        }
        while(second<= high){
            temp[i] = arr[second];
            i++;
            second++;
        }

        for(int j=law; j<=high; j++){
            arr[j] = temp[j];
        }


    }

}
