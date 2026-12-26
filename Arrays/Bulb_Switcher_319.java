package DSA.Arrays;

import java.util.Arrays;

public class Bulb_Switcher_319 {
    public static int bulbSwitch(int n) {

        if (n==0)return 0;
        if (n==1)return 1;
        boolean bulb[]=new boolean[n];
        Arrays.fill(bulb,true);

      return  (int) Math.sqrt(n);



//        return 0;
    }
    public static void main(String args[]){
        int n=3;

        System.out.println(bulbSwitch(n));
    }
}
