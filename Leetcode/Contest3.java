package Leetcode;

import java.util.*;

class Contest3 {
    public static void main(String[] args) {
        Contest3 obj = new Contest3();
//        System.out.println(obj.minMirrorPairDistance(new int[]{12,21,45,33,54}));
//        System.out.println(obj.reverseWords("flower skysunsun artbird zero chair"));
        System.out.println(obj.minMoves(new int[]{-10,4,5}));
    }
//    public int minMirrorPairDistance(int[] nums) {
//        Map<Integer,Integer> obj = new HashMap<>();
//        int min = Integer.MAX_VALUE;
//        Set<Integer> o =  new HashSet<>();
//        for(int i= 0; i<nums.length ; i++){
//            int n = nums[i];
//            int r = reverse(n);
//            int ans = obj.getOrDefault(reverse(r),-1);
////Arrays.copyOfR
//            if(ans==-1)
//            {    obj.put(reverse(r),i);
//                obj.put(r,i);
//                o.add(reverse(r));
//            }
//            else if(o.contains(r)){
//                min = Math.min(min,i-ans);
//            }
//        }
//        return min==Integer.MAX_VALUE?-1:min;
//    }
//    int reverse(int n){
//        int r = 0;
//        while(n>0){
//            r = r*10+(n%10);
//            n/=10;
//        }
//        return r;
//    }
//public long[] minOperations(int[] nums, int k, int[][] queries) {
//     long[] ans = new long[queries.length];
//    for(int i =0 ; i<queries.length; i++){
//        int[] obj = Arrays.copyOfRange(nums,queries[i][0],queries[i][1]+1);
//        Arrays.sort(obj);
//        int mid = obj[obj.length/2];
//        int count =0;
//        int f =0;
//        for(int j = 0 ; j<obj.length ; j++){
//            if((mid-obj[j])%k== 0){
//                count += ((Math.abs(mid-obj[j]))/k);
//            }
//            else{
//                f = -1;
//                break;
//            }
//        }
//        f = (f==-1)?-1:count;
//        ans[i] = f;
//    }
//    return ans;
//}

public String reverseWords(String s) {
        /*
        Q -> Stirng have spaces
        first vowel count will be
        the number of words having
        same amount of vowel will be reverse
        rest all are same

        10^5

        observation

       lets count  vowels in each word then store the first index of the word to reverse
       immediately
        */
    StringBuilder obj =new StringBuilder();
    int i =0 ;
    int v =0;
    while(s.charAt(i)!=' '){
        if(s.charAt(i)=='a'|| s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u'){
            v++;
        }
        i++;
    }
    int vcop = v;
    obj.append(substring(s,0,i+1));
    i++;
    StringBuilder ok = new StringBuilder(s);
    while(i<s.length()){
        if(vcop==0)break;
        int v1=0;
        int curr = i;
        for(;i<s.length() && s.charAt(i)!=' ';i++){
            if(s.charAt(i)=='a'|| s.charAt(i)=='e'||s.charAt(i)=='i'||s.charAt(i)=='o'||s.charAt(i)=='u'){
                v1++;
            }
        }
        if(v1==v){
            obj.append(reverse(s,curr,i-1));
            obj.append(" ");
            vcop--;
        }
        else obj.append(substring(s,curr,i+1));
        i++;
    }
    if(i<s.length())  obj.append(substring(s,i,s.length()));
    return obj.toString();
}
    String substring(String s, int i , int j){
        String ll="";
        for(int k = i ; k<j && k<s.length() ; k++){
            ll+=s.charAt(k);
        }
        return ll;
    }
    String reverse(String sp,  int i , int j){
    String op = substring(sp,i,j+1);
    StringBuilder s = new StringBuilder(op);
    i = 0;
    j = s.length()-1;
        while(i<j){
            char a= s.charAt(i);
            s.setCharAt(i,s.charAt(j));
            s.setCharAt(j,a);
            i++;
            j--;
        }
        return s.toString();
    }
    public long minMoves(int[] balance) {
        int i =0;
        for(int j:balance){
            if(j<0)break;
            i++;
        }
        if(i==balance.length)return 0;
        long diff = balance[i];
        int prev = (i-1+balance.length)%balance.length;
        int after = (i+1)%balance.length;
        boolean mataa= false;
        long score =0;
        int fif =1;
        while(diff<0 && prev!=after &&(prev!=i || after!=i)){

            long m = balance[prev]+balance[after];
            score += Math.min(m,Math.abs(diff))*fif;
            diff+=m;
            fif++;

            prev = (prev-1+balance.length)%balance.length;
            if(prev == after) {
                mataa = true;
                break;
            }
            after = (after+1)%balance.length;
        }
        if(!mataa && prev == after && diff<0){
            long m = balance[prev];
            score += Math.min(m,Math.abs(diff))*fif;
            diff+=m;
        }
        return diff<0 ?-1:score;
    }
}
