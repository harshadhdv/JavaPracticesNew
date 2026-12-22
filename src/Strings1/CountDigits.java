package Strings1;

import javax.swing.text.html.StyleSheet;
import java.util.Scanner;

//14. Count Digits in a String
public class CountDigits {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str = s.nextLine();
        int digits = 0 ;
        for (int i = 0 ; i <str.length() ; i++){
            if (Character.isDigit(str.charAt(i))){
                digits++;
            }
        }
        System.out.println(digits);
    }
}
