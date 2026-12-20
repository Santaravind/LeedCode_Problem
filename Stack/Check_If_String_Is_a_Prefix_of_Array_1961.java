package DSA.Stack;

public class Check_If_String_Is_a_Prefix_of_Array_1961 {
    public static boolean StringValidation(String s, String []words){

        StringBuilder st=new StringBuilder();
        for (String word:words){
            st.append(word);
            if (st.length()>s.length()){
                return false;
            }
            if (st.length()==s.length()){
                if (s.equals(st.toString())){
                    return true;
                }
            }
        }
        return false;
    }
    public static void main(String args[]){
        String s="iloveleetcode";
        String words[]={"i","love","leetcode","apples"};


        System.out.println(StringValidation(s,words));

    }
}
