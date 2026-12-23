package Strings2;

import java.util.Arrays;
import java.util.Scanner;

//27. Convert String into Character Array
//Input: Java
//Output: [J, a, v, a]
//Then convert the character array back into a String.
public class StringToCharArr {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str = s.nextLine();
        //approach 1 : manual String to Character Array :
        char[] strch = new char[str.length()];
        for (int i = 0 ; i < str.length() ; i++){
            strch[i]=str.charAt(i);
        }
        System.out.println(Arrays.toString(strch));

        //approach 2 : using built-in methods :
        char[] ch = str.toCharArray();
        System.out.println(Arrays.toString(ch));

        //approach 3 : manual Character Array to StringBuilder and then String :
        StringBuilder sb = new StringBuilder(strch.length);
        for (int i = 0 ; i < strch.length ; i++){
            sb.append(strch[i]);
        }
        String str2 = sb.toString();
        System.out.println(str2);
        //you can also use enhanced for loop .

        //approach 4 : using built-in methods :
        String str3 = new String(ch);
        System.out.println(str3);
    }
}
