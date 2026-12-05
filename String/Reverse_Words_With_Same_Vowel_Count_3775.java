package DSA.String;

public class Reverse_Words_With_Same_Vowel_Count_3775 {
    public static int countVowel(String s){
        int a=0;
         for (char c: s.toCharArray()){
             if (c=='a'||c=='i'||c=='o'||c=='u'||c=='e'){
                 a++;
             }
         }
        return a;
    }
    public static String reverseString(String s){
        int left=0;
        int right=s.length()-1;
        char ch[]=s.toCharArray();
        while (left<right){
            char c=ch[left];
            ch[left]=ch[right];
            ch[right]=c;
            left++;
            right--;
        }
        return String.valueOf(ch);
    }
    public static String reverseWords(String s) {

         String sb[]=s.split(" +");
         int vowel=countVowel(sb[0]);
         StringBuilder sB=new StringBuilder();
         sB.append(sb[0]);

         for (int i=1; i<sb.length; i++){
             sB.append(" ");
           int count=countVowel(sb[i]);
            if (vowel==count){
                sB.append(reverseString(sb[i]));
            }else {
                sB.append(sb[i]);
            }

         }
        return String.valueOf(sB);
    }
    public static void main(String args[]){
//        String st="cat and mice";
//        String st="book is nice";
        String st="banana healthy";
        System.out.println(reverseWords(st));
    }
}
