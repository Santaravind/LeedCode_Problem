package DSA.String;

public class Replace_All_Digits_with_Characters_1844 {
    public static void main(String args[]){
        String  s = "a1c1e1";
        StringBuilder sb=new StringBuilder();
//        char c='a'+1;
//        int d='1'-1;
//        System.out.println(d);
//        System.out.println(c);
//        System.out.println(Character.getNumericValue('2'));
//        System.out.println((char) (sb.charAt(sb.length()-1)+Character.getNumericValue('2')));
        for (char x : s.toCharArray()){
            if (Character.isDigit(x)){
//                int digit=Character.getNumericValue(x);

                char c= (char) (sb.charAt(sb.length()-1)+Character.getNumericValue(x));
                sb.append(String.valueOf(c));
            }else {
                sb.append(x);
            }
        }

        System.out.println(sb);
    }
}
