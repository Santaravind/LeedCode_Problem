package DSA.Stack;

import java.util.Arrays;
import java.util.Stack;

public class NextGrater {
    public static void main(String args[]){
        int num[]={2,1,5,6,2,3};
        Stack<Integer>stack=new Stack<>();
        int reuslt[]=new int[num.length];
        Arrays.fill(reuslt,-1);

        for (int i=0; i<num.length; i++){
            while(!stack.isEmpty()&&num[i]>num[stack.peek()]){
                int index=stack.pop();
                reuslt[index]=num[i];
            }

            stack.push(i);
        }

        for (int v : reuslt){
            System.out.print(v+ " ");
        }
    }
}
