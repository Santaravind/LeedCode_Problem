package DSA.String;

import java.util.Stack;

public class Longest_Valid_Parentheses_32 {
//    given s
//    st = [−1]               // base index
//            for i ← 0 to n − 1:
//            if s[i] == "(": push i
//    else:
//    pop
//        if st empty: push i   // new base
//        else: best = max(best, i − st.top)
//return best
    public static void main(String arg[]){
        String s="(()";
        int best=Integer.MIN_VALUE;
      char []ch=s.toCharArray();
        Stack<Integer>st=new Stack<>();
      for (int i=0; i<s.length(); i++){
          if (ch[i]=='('){
              st.push(i);
          }else {
               if (!st.isEmpty())st.pop();
          }
              if (st.isEmpty()) st.push(i);
              else best=Math.max(best,i-st.peek());

      }

        System.out.println(best);
    }
}
