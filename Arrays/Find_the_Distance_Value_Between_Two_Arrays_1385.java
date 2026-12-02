package DSA.Arrays;

public class Find_the_Distance_Value_Between_Two_Arrays_1385 {
    public static int findTheDistanceValue(int[] arr1, int[] arr2, int d) {

//            boolean count=true;
            int ans=0;
            for (int i=0; i<arr1.length; i++){
              boolean  count=true;
                for (int j=0; j<arr2.length; j++){
                    if(Math.abs(arr1[i]-arr2[j])<=d){
                        count=false;
                        break;
                    }
                }
                if (count)ans++;
            }

        return ans;
    }
    public static void main(String args[]){
        int arr1[]={2,1,100,3};
        int arr2[]={-5,-2,10,-3,7};
        int d=6;
        System.out.println(findTheDistanceValue(arr1,arr2,d));
    }
}
