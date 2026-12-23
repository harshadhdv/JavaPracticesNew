package Strings2;

import java.util.Scanner;

//24. Remove All Spaces
//Input: Java is powerful
//Output: Javaispowerful
public class RemoveSpaces {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str = s.nextLine();
        //approach 1 : using replace() method :
        System.out.println(str.replace(" ",""));

        //approach 2 : using a stringbuilder and append method :
        StringBuilder sb = new StringBuilder(str.length());
        //adding str.length() to the stringbuilder declaration .
        //Since the resulting string cannot exceed the original string's length,
        // this avoids unnecessary internal capacity expansion.
        for (int i = 0 ; i <str.length() ; i++){
            char ch = str.charAt(i);
            if (ch !=' ') {
                sb.append(ch);

            }
        }
        System.out.println(sb);

        //approach3 : using replaceAll() method :
        System.out.println(str.replaceAll("\\s+",""));
    }
}
