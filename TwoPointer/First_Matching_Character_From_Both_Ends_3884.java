package DSA.TwoPointer;

public class First_Matching_Character_From_Both_Ends_3884 {
    public static int firstMatchingIndex(String s) {

              int i=0;
              int n=s.length();
              while (i<n){
                  if (s.charAt(i)==s.charAt(n-i-1)){
                      return i<n-i-1?i:n-i-1;
                  }
                  i++;
              }


        return -1;
    }
    public static void main(String args[]){
//        String s="abc";
        String s="abcdab";

        System.out.println(firstMatchingIndex(s));
    }
}
