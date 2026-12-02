package DSA.Arrays;

import java.util.*;

public class Majority_Element_II_229 {
    public static List<Integer> majorityElement(int[] nums) {
       List<Integer>list=new ArrayList<>();
        int m=nums.length;
//        Given an integer array of size n, find all elements
//        that appear more than ⌊n / 3⌋ times.
        Map<Integer,Integer>map=new HashMap<>();
        for (int n:nums){
           map.put(n,map.getOrDefault(n,0)+1);
        }

         for (Integer key:map.keySet()){
             int x=map.get(key);
             if (x>(m/3)){
                 list.add(key);
//                 return List.of(key);
             }
         }


        return list;
    }
    public static void main(String args[]){
        int nums[] = {1,3,3,2,2};

        System.out.println(majorityElement(nums));
    }
}
