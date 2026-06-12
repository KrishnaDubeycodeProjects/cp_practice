package SkillFullSaturday;

public class Index {
    public static void main(String[] args) {
        int[] arr = {-7,1,5,2,-4,3,0};
        System.out.println(equilibrium(arr));

    }
    static int equilibrium(int[] arr){
        int sum=0;
        for (int i : arr) {
            sum+=i;
        }
        int left =0;
        for (int i = 0; i <arr.length ; i++) {

            int right=sum-left-arr[i];
            if(left==right){
               return i;
            }
            left+=arr[i];
        }
        return -1;
    }
}
