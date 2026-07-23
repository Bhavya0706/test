public class max_consicutive_ones {
    public static void main(String[] args) {
        int[] arr = {1,1,1,1,0,0,0,1,1,1,1,1,1,0,0,1,1,1,1,1,1,1,1,1,1,1,0};
        int i =0;
        int count = 0;
        int max = 0;
        while(i<arr.length){
         
         if(arr[i] == 1){
            count++;
           max = Math.max(count, max);
         }else{
            count = 0;
         }
       
        i++;
          }

        
        System.out.println(max);
    }
}
