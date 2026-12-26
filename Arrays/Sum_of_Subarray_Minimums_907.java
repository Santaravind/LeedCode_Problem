package DSA.Arrays;

import java.util.ArrayDeque;
import java.util.Deque;

public class Sum_of_Subarray_Minimums_907 {
    public static void main(String args[]){
//        arr = [3,1,2,4]
//        output=17

        int nums[]={3,1,2,4};
        int sum=0;

        Deque<Integer>stack=new ArrayDeque<>();
        for (int i: nums){
            if (!stack.isEmpty()&&stack.peek()<i){
                sum+=stack.pop();
                stack.push(i);
            }
            stack.push(i);
        }

//
//        for (int i=0; i<nums.length; i++){
//            int min=nums[i];
//            for (int j=i+1; j< nums.length; j++){
//                min=Math.min(min,nums[j]);
//            }
//            sum+=min;
//        }
        System.out.println(sum);
    }
}
