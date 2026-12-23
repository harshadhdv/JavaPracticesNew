package Strings2;

import java.util.Scanner;

//29. Capitalize Every Word
//Input: java is a programming language
//Output: Java Is A Programming Language
public class CapitalizeWords {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a sentence : ");
        String str = s.nextLine();
        StringBuilder sb = new StringBuilder(str.length());

        for (int i = 0 ; i < str.length() ; i++){
            if (!Character.isWhitespace(str.charAt(i)) && (i==0 || Character.isWhitespace(str.charAt(i-1)))){
                sb.append(Character.toUpperCase(str.charAt(i)));
            }
            else {
                sb.append(str.charAt(i));
            }
        }
        System.out.println(sb);
    }
}
