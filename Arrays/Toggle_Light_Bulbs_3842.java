package DSA.Arrays;
import java.util.*;

public class Toggle_Light_Bulbs_3842 {
    public static List<Integer> toggleLightBulbs(List<Integer> bulbs) {
             List<Integer>ans =new ArrayList<>();
//        Map<Integer, Boolean>map=new HashMap<>();
//        for (int i=0; i<bulbs.size(); i++){
//            if (map.containsKey(bulbs.get(i))){
//                if (map.get(bulbs.get(i))==true){
//                    map.put(bulbs.get(i),false);
//                }else {
//                    map.put(bulbs.get(i),true);
//                }
//            } else   map.put(bulbs.get(i),true);
//        }
//        for (Integer boot : map.keySet()){
//            if (map.get(boot)==true){
//               ans.add(boot);
//            }
//        }
//        Collections.sort(ans);

        boolean on[] =new boolean[101];
         Arrays.fill(on,false);

        for (int i:bulbs){
            if (on[i]==true)on[i]=false;
            else if(on[i]==false)on[i]=true;
        }
        for (int i :bulbs){
            if (on[i]==true&&!ans.contains(i))ans.add(i);
        }


        Collections.sort(ans);
        return ans;


    }
    public static void main(String args[]){
//      List<Integer>list=new ArrayList<>(List.of(10,30,20,10));
      List<Integer>list=new ArrayList<>(List.of(98,54,6,34,66,63,52,39,62,46,75,28,65,18,37));
        System.out.println(toggleLightBulbs(list));

    }
}
