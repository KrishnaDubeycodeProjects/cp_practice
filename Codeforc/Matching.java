package Codeforc;
public class Matching {
    public static void main(String[] args) {
        System.out.println(matching("adcadde","adcadcaddcadde"));
    }
    public static int matching(String t, String s){
        int l = t.length();
        int sl = s.length();
        if(l>=sl) {
           if(l>sl) return -1;
           return t.equals(s)?0:-1;
        }
        int[] tarr = new int[l];
        int index = 1;
        int jindex =0;
 while(index<l){
     if(t.charAt(jindex)==t.charAt(index)){
         tarr[index]=++jindex;
         index++;
     }
     else{
         if(jindex>0){
             jindex--;
             jindex = tarr[jindex];
         }else{
           index++;
         }
     }
 }
        int i= 0;
        int j =0;
        while(j<sl && i<l){
            if(s.charAt(j)==t.charAt(i)) {
                j++;
                i++;
                if(i == l)return j-i;
            }
            else{
                if(i == 0) {
                    j++;
                    continue;
                }
                j--;
                i--;
               int st =  tarr[i];
               if(st ==0) {
                   i = 0;
                   j++;
               }
               else{
                   j++;
                   i=st;
               }
            }
        }
        return -1;
    }
}
