public class missing_and_repeating_number {
    public static void main(String[] args) {
                // arr of size N , number from 1 to N
                // there will be one missing number and one extra repeating number 
            int[] nums = {2,5,1,3,4,1};
            int n = nums.length;
            long sn = (n*(n+1))/2;
            long s2n = (n*(n+1)*(2*n+1)/6);
            long s = 0;
            long s2 = 0;
            for(int i =0; i<nums.length; i++){
                s += nums[i];
                s2 += nums[i]*nums[i];
            }

            long val1 = sn - s;
            long val2 = s2n - s2;
            val2 = val2/val1;
            long missing = (val1 + val2)/2;
            long repeating = missing-val1;
            System.out.println(missing);
            System.out.println(repeating);

    }
}
