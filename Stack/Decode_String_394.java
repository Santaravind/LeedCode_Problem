package DSA.Stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

public class Decode_String_394 {

    public static String decodeString(String s) {

//        Stack<Integer>num=new Stack<>();
//        Stack<Character>ans=new Stack<>();
//        StringBuilder sb=new StringBuilder();
//
//        for (char b : s.toCharArray()){
//            if (Character.isDigit(b)){
//                int z=Integer.parseInt(String.valueOf(b));
//                num.push(z);
//            }else {
//                ans.push(b);
//            }
//        }
//        System.out.println(num);
//        System.out.println(ans);
//        int n=0;
//        while (!num.isEmpty()||!ans.isEmpty()){
//
//            if (!num.isEmpty()){
//                n =num.pop();
//            }
//            StringBuilder temp=new StringBuilder();
//            if (ans.pop()==']') {
//                while (ans.peek() != '[') {
//                    temp.append(ans.pop());
//                }
//            }
//
//            sb.repeat(temp,n);
//        }
//    return sb.reverse().toString();

        Deque<Integer>num=new ArrayDeque<>();
        Deque<String>ans=new ArrayDeque<>();
        int n=0;
        for (char ch :  s.toCharArray()){
            if (Character.isDigit(ch)){
                n=n*10+(ch-'0');
            }else if (ch=='['){
                num.push(n);
                n=0;
                ans.push("[");
            }else if (ch==']'){
                int k=num.pop();
                StringBuilder sb=new StringBuilder();
                while (!ans.isEmpty()&&!ans.peek().equals("[")){
                       sb.append(ans.pop());
                }
                ans.pop();
                String res=sb.toString().repeat(k);
                ans.push(res);
            }else{
                ans.push(String.valueOf(ch));
            }
        }

        StringBuilder result=new StringBuilder();
        while (!ans.isEmpty()){
            result.append(ans.pop());
        }

        return  result.reverse().toString();
    }

    public static void main(String args[]){
        String s="3[a]2[bc]";
//        String s="2[abc]3[cd]ef";

        System.out.println(decodeString(s));
    }
}
