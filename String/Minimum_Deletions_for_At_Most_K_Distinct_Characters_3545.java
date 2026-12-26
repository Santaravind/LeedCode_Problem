package DSA.String;

import java.util.*;

public class Minimum_Deletions_for_At_Most_K_Distinct_Characters_3545 {
    public static void main(String args[]){
        String st="aaabbccc";
//        String st= "yyyzz";
        int k=2;
        Map<Character, Integer> map = new HashMap<>();
        for (char ch : st.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        List<Integer> freq = new ArrayList<>(map.values());
        Collections.sort(freq);

        int deletions = 0;
        for (int i = 0; i < freq.size() - k; i++) {
            deletions += freq.get(i);
        }
        System.out.println(deletions);
    }
}
