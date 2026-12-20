package DSA.Arrays;

public class Sum_of_Subarray_Ranges_2104 {
    public static void main(String args[]){
        int nums[]={1,2,3};

        long sum=0;
        for (int i=0; i<nums.length; i++){
            int min=nums[i];
            int max=nums[i];
            for (int j=i+1; j<nums.length;j++){
                min=Math.min(min,nums[j]);
                max=Math.max(max,nums[j]);
                sum+=(long)max-min;
            }

        }
//        for (int i = 0; i < nums.length; i++) {
//            int min = nums[i];
//            int max = nums[i];
//
//            for (int j = i + 1; j < nums.length; j++) {
//                min = Math.min(min, nums[j]);
//                max = Math.max(max, nums[j]);
//                sum += (long) max - min; // Add range for EVERY subarray [i..j]
//            }
//        }


        System.out.println(sum);
    }
}
