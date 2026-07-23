
import java.util.ArrayList;
import java.util.List;

public class moose_voting_algoritham {
    // find the majority element< grater than n/2 count>
    public static void main(String[] args) {
      
       
        int[] nums = {5,1,5,1,5,1,7,1,7,1,7,1,5,1,9,1,3,1,7,1,4,1,7,1,8,1,5,1,7,1,7,1,2,1,5,1,5,1,3,1,1};
        int[] arr = {1,2,3,1,2,3,1,3};
       majoritynby2(nums);
       majoritynby3(arr);
    }

    static void majoritynby2(int[] nums){
        int count = 0;
        int element = 0;
        for(int i=0; i<nums.length; i++){
            if(count == 0){
                element = nums[i];
            }

            if(nums[i] == element){
                count++;
            }else{
                count--;
            }
}
int freq =0;

for (int i = 0; i < nums.length; i++) {
if(nums[i] == element){
freq++;
}
}
if(freq > nums.length/2){
System.out.println("element: "+element);
System.out.println("frequency: " + freq);
}else{
System.out.println("majority element not exist");
}
    }




    static void majoritynby3(int[] nums){
        int count1 = 0;
        int count2 = 0;
        int ele1 = Integer.MIN_VALUE;
        int ele2 = Integer.MIN_VALUE;

     for(int i=0; i<nums.length; i++){
        if(count1 == 0 && nums[i]!=ele2){
            ele1 = nums[i];
            count1++;
        }else if(count2 == 0 && nums[i]!=ele1){
            ele2 = nums[i];
            count2++;
        }else if(nums[i] == ele1){count1++;}
        else if(nums[i] == ele2){count2++;}
        else{
            count1--;
            count2--;
        }
     }
     int freq1 = 0;
     int freq2 =0;
     List<Integer> list = new ArrayList<>();
for(int i=0; i<nums.length; i++){
if(nums[i] == ele1){freq1++;}else if(nums[i] == ele2){freq2++;};

}
if(freq1 > nums.length/3){
    list.add(ele1);
};
if(freq2 > nums.length/3){
    list.add(ele2);
}
System.out.println("greater than n/3:  "+list);
    }
}
