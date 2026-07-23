public class maximum_subarray_sum {
    // give the maximum sub array sum
    // we will use kedense algoritham
    // two variables 1.max 2.sum 
    // start from first add that into the sum , replace with max if it is greater than max
    // if it ha minus value means (sum<0) make sum=0 and go forwarrd; if sum(>=0) just go farward 
    //(logic is if there is a value less than 0 that it will make lesser our max value)
    //(if greater than 0 it will to maximize our sum)
    public static void main(String[] args) {
        int[] nums= {-2,-3,4,-1,-2,1,5,-3};
        int max = Integer.MIN_VALUE;
        int sum =0;
        int start = 0;
        int ansstart = 0;
        int ansend = 0;
        for (int i = 0; i < nums.length; i++) {
            if(sum == 0){// starting of the new sub array
 start = i;
            }
          
            sum = sum + nums[i];
            if(sum>max){
              max = sum;
              ansstart = start;
              ansend = i;
  
            }
            if(sum<0){
                sum = 0;
            }
        }
        System.out.println(max);
    System.out.println("from :"+ ansstart + "  to :" + ansend);
    }
}
