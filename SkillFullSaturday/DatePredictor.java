package SkillFullSaturday;

import java.util.Scanner;

public class DatePredictor {
    // Finding how many there is a leap year leap =(0 to n-1)
    // Finding how many years remains except leap year remain =(n-1-leap)
    // (leap*2 + remain*1) % 7 will give the shift of the day from initial position will be seen in current year of 1 jan day
    // in current year to current date  finding by firstly  current year is leap year or not
    // if not a leap year then make an array of non-leap year in which month no. of days like 31,28,31,30...31
    // if leap year then 31,29...31
    // from jan to current-1 number of days will be sum and % 7 which gives shift from initial month will be seen in current month
    // number of days % 7 will give shift in current day from 1 date of current month and then this collective sum % 7 gives as answer

    public static void main(String[] args) {
        System.out.println("Date | Month | Year");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter : ");
    int date = sc.nextInt();
    int month = sc.nextInt();
    int year= sc.nextInt();
    String[] days = {"Monday","Tuesday","Wednesday","Thursday","Friday","Saturday","Sunday"};
     int YearShift = leapCountShift(year-1);
     int monthShift = monthShift(month-1,year);
     int dayShift = dayShift(date);
     int day = (YearShift+monthShift+dayShift)%7;
        System.out.println(days[day]);
//        String s = "z#l*";
//        StringBuilder a = new StringBuilder(s.length());
//        for(int i= 0 ; i<s.length();i++ ){
//            char e =s.charAt(i);
//            if(e>=97 && e<=122){
//                a.append(e);
//            }
//            else if(e==42){
//                a.deleteCharAt(a.length()-1);
//            }
//           else if(e==35){
//                a.append(a.toString().repeat(1));
//            }
//           else if(e==37){
//                a.reverse();
//            }
//
//
//        }
//        System.out.println(a.toString());

    }
    static int leapCountShift(int n){
        int rem = n/100;
        int exceed = n/4;
        int common = n/400;
        int count =  (exceed-rem)+common;
        int remain = n-count;
       return (remain+count*2)%7;
    }
    static int monthShift(int n,int year){
        int[] non_leap = {31,28,31,30,31,30,31,31,30,31,30,31};
        int[] leap = {31,29,31,30,31,30,31,31,30,31,30,31};
        int sum =0;
        boolean current = currentLeap(year);
            for (int i = 0; i <n; i++) {
                if(current) {
                    sum += leap[i];
                }
                else{
                    sum+=non_leap[i];
                }
            }
        return (sum)%7;
    }
    private static boolean currentLeap(int n){
        if(n%400==0){
            return true;
        }
        else if(n%4==0&&n%100!=0){
            return true;

        }
        return false;
    }
    static int dayShift(int n){
        return n%7-1;
    }

}
