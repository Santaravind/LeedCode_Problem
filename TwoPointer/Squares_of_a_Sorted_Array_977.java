package DSA.TwoPointer;

import java.util.Arrays;

public class Squares_of_a_Sorted_Array_977 {
    public static int[] sortedSquares(int[] nums) {

        int ans[]=new int[nums.length];
        int left=0;
        int right=nums.length-1;
        int x=nums.length-1;
        while(left<=right){
            if(nums[left]*nums[left]>nums[right]*nums[right]){
                ans[x--]=nums[left]*nums[left];
                left++;
            }else{
                ans[x--]=nums[right]*nums[right];
                right--;
            }
        }


        return  ans;
    }
    public static void main(String args[]){
//        int arr[]={-4,-1,0,3,10};
        int arr[]={-7,-3,2,3,11};
        System.out.println(Arrays.toString(sortedSquares(arr)));
    }
}
