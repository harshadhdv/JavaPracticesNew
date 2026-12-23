package Strings2;

import java.util.Scanner;

//26. Replace a Character
//Replace every occurrence of a given character.
//Input: banana
//Replace: a
//With: o
//Output: bonono
//Solve with and without replace().
public class ReplaceChar {
    static void main() {
        //static void main() valid only in Java25 .
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str = s.nextLine();

        System.out.println("Enter target : ");
        char target = s.next().charAt(0);
        System.out.println("Enter change : ");
        char change = s.next().charAt(0);
        //This makes both approaches dynamic and consistent.

        //approach 1 : with replace() method :
        System.out.println(str.replace(target,change));

        //approach 2 : without replace() method :
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0 ; i <str.length() ; i++){
            if(str.charAt(i)==target){
                sb.append(change);
            }
            else {
                sb.append(str.charAt(i));
            }
        }
        System.out.println(sb);
    }
}
