package DSA.String;

import java.util.HashMap;
import java.util.Map;

public class Kth_Distinct_String_in_an_Array_2053 {
    public static String kthDistinct(String[] arr, int k) {

        Map<String,Integer> map=new HashMap<>();

        for (String ch :arr){
                map.put(ch,map.getOrDefault(ch,0)+1);
        }

        System.out.println(map);
        StringBuffer sb=new StringBuffer();
        for (String s : arr) {
            if (map.get(s) == 1 && --k == 0) {
                return s;
            }
        }
//        System.out.println(sb);
//        return k>sb.length()?"":String.valueOf(sb.charAt(k-1));
        return  "";
    }
    public static void main(String args[]){
//       String arr[] = {"d","b","c","b","c","a"};
//        int k = 2;
//        String arr[]={"a","b","a"};
        String arr[]={"aaa","aa","a"};
        int k = 1;
        System.out.println(kthDistinct(arr,k));
    }
}
