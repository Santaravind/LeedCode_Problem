package DSA.Arrays;

public class A_Number_After_a_Double_Reversal_2119 {

    public static void main(String args[]){
//        int n=526;
        int n=1800;
        int m=n;
        int rev1=0;
        while(m!=0){
            int rem=m%10;
            rev1=rev1*10+rem;
            m/=10;
        }
        int rev2=0;
        while (rev1!=0){
            int rem=rev1%10;
               rev2=rev2*10+rem;
               rev1/=10;

        }
        if (rev2==n){
            System.out.println(true);
        }else {
            System.out.println(false);
        }
    }
}
