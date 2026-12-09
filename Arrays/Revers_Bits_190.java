package DSA.Arrays;

public class Revers_Bits_190 {
    public static void main(String args[]){
//        int n=43261596;
        int n= 2147483644;

        int arr[]=new int[32];
        int i=0;
        while(n!=0){
            int rem=n%2;
            arr[i++]=rem;
            n=n/2;
        }
       int ans=0;
       int k=0;
        for (int j=arr.length-1; j>=0; j--){
            ans+=Math.pow(2,k++)*arr[j];
        }

        System.out.println(ans);

//        for (int x:arr){
//            System.out.print(x+" ");
//        }
    }
}
