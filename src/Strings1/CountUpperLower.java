package Strings1;

import java.util.Scanner;

//13. Count Uppercase and Lowercase Letters
public class CountUpperLower {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the String : ");
        String str = s.nextLine();
        int upper = 0 ;
        int lower = 0 ;
        for (int i = 0 ; i<str.length() ; i++){
            if(Character.isUpperCase(str.charAt(i))){
                upper++;
            }
            if (Character.isLowerCase(str.charAt(i))){
                lower++;
            }
        }
        System.out.println("UpperCase : " + upper);
        System.out.println("LowerCase : " + lower);
    }
}
