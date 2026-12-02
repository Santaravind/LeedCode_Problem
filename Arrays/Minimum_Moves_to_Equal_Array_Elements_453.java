package DSA.Arrays;

import java.util.Arrays;

public class Minimum_Moves_to_Equal_Array_Elements_453 {
    public static void main(String args[]){
        int nums[]={1,2,3};

        Arrays.sort(nums);
        int n=nums.length;
        int i=0;
        int j=0;

            if ((nums[i]==nums[n-1])&&(nums[i+1]==nums[n-1])){
                System.out.println(j);

            }
                for (int t=0; t<n; t++){
                    nums[t]=nums[t]+1;
                }
                j++;
                Arrays.sort(nums);






    }
}
