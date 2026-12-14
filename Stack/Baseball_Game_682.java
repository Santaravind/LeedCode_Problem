package DSA.Stack;


//You are given a list of strings operations, where operations[i]
//is the ith operation you must apply to the record and is one of the following:
//
//An integer x.
//Record a new score of x.
//'+'.
//Record a new score that is the sum of the previous two scores.
//        'D'.
//Record a new score that is the double of the previous score.
//'C'.
//Invalidate the previous score, removing it from the record.

import java.util.Stack;

public class Baseball_Game_682 {
    public static int calPoints(String[] operations) {
        Stack<Integer>stack =new Stack<>();
        for (String s :operations){
           if (s=="C"){
            stack.pop();
           } else if (s=="D") {
               int d=stack.peek();
//               stack.push(d)
               stack.push(d*2);
               System.out.println(stack);
           } else if (s=="+") {
               if (stack.size()>1){
                   int d=stack.pop();
                   int c=stack.pop();
                   stack.push(c);
                   stack.push(d);
                   stack.push(d+c);
                   System.out.println(stack);
               }
           }else  {
               int d=Integer.valueOf(s);
               stack.push(d);
               System.out.println(stack);
           }
        }
        int sum=0;
        while (!stack.isEmpty()){
            sum+=stack.pop();
        }

        return sum;
    }
    public static void main(String args[]){
//        ops = ["5","2","C","D","+"]
//        ops = ["5","-2","4","C","D","9","+","+"]
//       String [] q={"5","2","C","D","+"};
       String [] q={"5","-2","4","C","D","9","+","+"};
//       String [] q={"1", "C"};
        System.out.println(calPoints(q));
    }
}
