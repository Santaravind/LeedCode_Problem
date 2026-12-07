package DSA.String;

public class Minimum_Number_of_Food_Buckets_Feed_the_Hamsters_2086 {
    public static int minimumBuckets(String hamsters) {

        int ans=0;
       int i=0;
       while (i<hamsters.length()){
           if (hamsters.charAt(i)=='H'){
               if (i+1<hamsters.length()&&hamsters.charAt(i+1)=='.'){
                   ans++;
                   i+=3;

               }else if (i-1>=0&&hamsters.charAt(i-1)=='.'){
                   ans++;
                   i++;
               }else {
                   return -1;
               }
           }else {
               i++;
           }

       }
       return ans;
    }
    public static  void main(String args[]){

        String  hamsters = "H.H";

        System.out.println(minimumBuckets(hamsters));
    }
}
