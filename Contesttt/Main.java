package Contesttt;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main{

    public static boolean matches(String s ,String s1){
        // Create a objet of pattern passing a regex expression
        Pattern pattern  = Pattern.compile(s,Pattern.COMMENTS);
        // PASSING  a matcher and then it matches

        Matcher matcher = pattern.matcher(s1);
        // als0 there is a matches function in a Pattern class which do the same way

        return matcher.matches();
    }
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        String numbers = scn.nextLine();
        String card = numbers.replaceAll("\\s", "");
        String visaRegex = "4\\d{15}";
        String masterCardRegex =  "(((5[12345])\\d{14})|((2[3-6]\\d{2}|222[1-9]|22[3-9]\\d|2[3-7][01]\\d|2720)\\d{12}))";;// put your code here
        String americanExpressRegex = "(34|37)\\d{13}";// put your code here

        if (card.matches(visaRegex)) {
            System.out.println("Visa");
        } else if (card.matches(masterCardRegex)) {
            System.out.println("MasterCard");
        } else if (card.matches(americanExpressRegex)) {
            System.out.println("AmericanExpress");
        } else {
            System.out.println("Card number does not exist");
        }
        // for text in a word
        // .*[jJ]ava.*
        String oo= "[a-z&&[^a-d]&&[^p-q]]";
        System.out.println("".matches(oo));
        System.out.println(matches(oo,"i"));

    }


}
