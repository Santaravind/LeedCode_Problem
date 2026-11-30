package DSA.TwoPointer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Two_Sum_II_Input_Array_Is_Sorted_167 {
    public static int[] twoSum(int[] numbers, int target) {

//             int arr[]={-1,-1};
//            int left=0;
//            int right=1;
//
//             while(left<numbers.length){
//                 if (numbers[left]+numbers[right]==target){
////                     return new int[]{left+1,right+1};
//                    arr[0]=left+1;
//                    arr[1]=right+1;
//                     return arr;
//                 }
//                 if (numbers[left]+numbers[right]<target
//                         &&
//                         numbers[left]<numbers[right]){
//                     left++;
//                 }else {
//                     right++;
//                 }
//             }
//
//

        Map<Integer,Integer> map=new HashMap<>();

        for (int i=0; i<numbers.length; i++){
            int com=target-numbers[i];
            if (map.containsKey(com)){
                return new  int[]{map.get(com),i+1};
            }
            map.put(numbers[i],i+1);
        }

        return new int[]{-1,-1};
    }
    public static void main(String args[]){
//        int arr[]={2,7,11,15};
        int arr[]={2,3,4};
        int target=6;

        System.out.println(Arrays.toString(twoSum(arr, target)));
    }
}
