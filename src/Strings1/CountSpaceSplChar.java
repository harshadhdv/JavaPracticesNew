package Strings1;

import java.util.Scanner;

//15. Count Spaces and Special Characters
public class CountSpaceSplChar {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a string :");
        String str = s.nextLine();
        int space = 0 ;
        int spl = 0 ;
        int spl2 = 0 ;
        for (int i = 0 ; i<str.length() ; i++){
            char ch = str.charAt(i);
            if (ch==' '){
                space++;
            }
            if (!Character.isLetterOrDigit(ch) && ch!=' '){
                spl++;
            }
            if(!Character.isDigit(ch) && !Character.isLetter(ch) && ch!=' '){
                spl2++;
            }
        }
        System.out.println("Space : " + space);
        System.out.println("Special : " + spl);
        System.out.println("Special 2 : " + spl2);
    }
}
