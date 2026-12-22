package Strings1;

import java.util.Scanner;

//16. Complete String Character Analysis
//Combine Questions 11–15 into a single program.
public class StringAnalysis {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str = s.nextLine();
        int upper = 0 ;
        int lower = 0 ;
        int space = 0 ;
        int digits = 0 ;
        int spl = 0 ;
        for (int i = 0 ; i < str.length() ; i++){
            char ch = str.charAt(i);
            if (Character.isUpperCase(ch)){
                upper++;
            }
            if (Character.isLowerCase(ch)){
                lower++;
            }
            if (ch==' '){
                space++;
            }
            if (Character.isDigit(ch)){
                digits++;
            }
            if (!Character.isDigit(ch) && !Character.isLetter(ch) && ch!=' '){
                spl++;
            }
        }
        System.out.println("Upper : " + upper);
        System.out.println("Lower : " + lower);
        System.out.println("Space : " + space);
        System.out.println("Digits : " + digits);
        System.out.println("Special : " + spl);
    }
}
