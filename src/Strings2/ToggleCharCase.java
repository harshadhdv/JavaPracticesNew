package Strings2;

import java.util.Arrays;
import java.util.Formattable;
import java.util.Scanner;

//23. Toggle Character Case
//Input: JaVa123
//Output: jAvA123
public class ToggleCharCase {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str = s.nextLine();
        char[] strch = new char[str.length()];
        //creating a mutable datatype arrays because strings are immutable .
        for (int i = 0 ; i <str.length() ; i++){
            char ch = str.charAt(i);
            if (Character.isUpperCase(ch)){
                strch[i]=Character.toLowerCase(ch);
            }
            else if (Character.isLowerCase(ch)){
                strch[i]=Character.toUpperCase(ch);
            }
            else {
                strch[i]=ch;
            }
        }
        System.out.println(new String(strch));
    }
}
