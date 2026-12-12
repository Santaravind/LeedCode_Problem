package DSA.Arrays;

public class Maximum_Product_of_Three_Elements_After_One_Replacement_3772 {
    public static void main(String arg[]){
//        int nums[]={-5,7,0};
        int nums[]={-4,-2,-1,-3};
        long m1=Integer.MIN_VALUE;
        long m2=Integer.MIN_VALUE;

        long s1=Integer.MAX_VALUE;
        long s2=Integer.MAX_VALUE;

        for(int x :nums){
            if(m1<x){
                m2=m1;
                m1=x;
            }else if(m2<x){
                m2=x;
            }
            if (s1>x){
                s2=s1;
                s1=x;
            }else if (s2>x){
                s2=x;
            }
        }

         final int a=100000;
        long ans=(long)Math.max(Math.max(m1*m2*a,s1*s2*a),-s1*m1*a);
        System.out.println(ans);




    }
}
