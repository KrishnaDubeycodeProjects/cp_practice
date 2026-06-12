package SkillFullSaturday;

public class Day6 {
    public static void main(String[] args) {
        System.out.println(Atoi("-123"));
        System.out.println(Atoi("1231231231311133"));
    }
    static int Atoi(String name){
        long n=0;
        int sign=1;
        boolean signO= false;
        for (int i = 0; i < name.length(); i++) {
            if(!signO &&n==0 && name.charAt(i)=='-'){
                sign= -1;
                signO=true;
            }
            else if(n==0 && name.charAt(i)==' '){
                continue;
            }
            else if(n>Integer.MAX_VALUE || n<Integer.MIN_VALUE)break;
            else if(name.charAt(i)>='0' && name.charAt(i)<='9'){
                n=n*10+name.charAt(i)-48;
            }
            else break;
        }
        n*=sign;
        if(n<Integer.MIN_VALUE){
            n=Integer.MIN_VALUE;
        }
        else if(n>Integer.MAX_VALUE){
            n=Integer.MAX_VALUE;
        }
        return (int)n;
    }


}
