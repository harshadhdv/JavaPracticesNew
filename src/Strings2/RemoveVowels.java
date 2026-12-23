package Strings2;

import java.util.Scanner;

//25. Remove All Vowels
//Input: Programming
//Output: Prgrmmng
public class RemoveVowels {
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str = s.nextLine();
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0 ; i <str.length() ; i++){
            char ch = Character.toLowerCase(str.charAt(i));
            if (ch!='a' && ch!='e' && ch!='i' && ch!='o' && ch!='u'){
                sb.append(str.charAt(i));
                //Remember: Use the converted character for comparison,
                // the original character for output whenever the original case must be preserved.
            }
        }
        System.out.println(sb);
    }
}
