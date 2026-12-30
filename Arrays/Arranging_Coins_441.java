package DSA.Arrays;

public class Arranging_Coins_441 {
    public static int arrangeCoins(int n) {
        int ans=0;
        int i=1;
        while (n>=i){
            if (n>=i){
                n=n-i;
                ans++;
            }
            i++;
        }
        return ans;
    }
    public static void main(String args[]){
        int n=1;
        System.out.println(arrangeCoins(n));
    }
}
