package DSA.Arrays;

import java.util.ArrayList;
import java.util.List;

public class Maximum_K_to_Sort_Permutation_3644 {

    public static int sortPermutation(int[] nums) {

//        List<Integer>  list =new ArrayList<>();
        int k=(1<<21)-1;
        boolean flag=true;
        for(int i=0; i<nums.length; i++){
            if(nums[i]!=i){
                k=k&nums[i];
                flag=false;
            }
        }

         if (flag) {
             return 0;
         }

        return k;
    }

    public static void main(String[] args) {
          int nums[]= {0,3,2,1};

        System.out.println(sortPermutation(nums));
    }
}
