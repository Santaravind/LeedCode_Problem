package DSA;

import java.util.ArrayList;
import java.util.List;

public class Number_Complement_476 {

    public static void main(String args[]){
        int n=1;

        List<Integer>list=new ArrayList<>();
        List<Integer>list2=new ArrayList<>();
        while (n!=0){
            int rem=n%2;
            if (rem==0)list.add(1);
            else if (rem==1)list.add(0);
            n/=2;
        }
//        System.out.println(list.reversed());
        list2.addAll(list.reversed());
        System.out.println(list2);
        int m=0;
        int j=0;
        for (int i=list2.size()-1; i >0; i--){
            m+=list2.get(i)*(int)Math.pow(2,j++);
        }
        System.out.println(m);
    }
}
