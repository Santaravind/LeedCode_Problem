package DSA.String;

import java.util.Stack;

public class Resulting_String_After_Adjacent_Removals_3561 {
    public static String resultingString(String s) {
//          int n=s.length();
//          if (n<=1) return s;
//        Stack<Character>st=new Stack<>();
//        for (char c : s.toCharArray()){
//            boolean pair=false;
//            if (!st.isEmpty()){
//                int diff=Math.abs(st.peek()-c);
//                pair=(diff==1)||(diff==25);
//            }
//            if (pair){
//                st.pop();
//            }else {
//                st.push(c);
//            }
//        }
//        StringBuilder sb=new StringBuilder(st.toString());
//        return sb.toString();
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (sb.length() > 0) {
                int diff = Math.abs(sb.charAt(sb.length() - 1) - c);
                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(sb.length() - 1);
                    continue;
                }
            }
            sb.append(c);
        }
        return sb.toString();
    }

    public static void main(String arg[]) {
//        String str="abc";
//        String str="adcb";
        String str = "zadb";
        System.out.println(resultingString(str));
    }
}
