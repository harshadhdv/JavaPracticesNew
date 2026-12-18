package Strings1;

import java.util.Scanner;
//1. Create and Print a String
//Declare a String variable containing your name and print it.
//2. Accept String Input
//Accept the user's full name using Scanner and display a welcome message.
//Understand the difference between next() and nextLine().
//3. Find String Length
//Find the length of a given string using length().
//4. Access Individual Characters
//Print the first, middle and last characters of a string.
//Handle even-length and empty strings appropriately.
//5. Traverse a String
//Print every character separately using a loop.
//6. Print Characters with Their Indices.
//7. Traverse a String in Reverse
//Print the characters from the last index to the first.
//8. Convert String Case
//Convert a string into uppercase and lowercase.
//9. Concatenate Two Strings
//Accept two strings and combine them using:
//- + operator
//- concat()
//- String.join()
//10. Check Empty and Blank Strings
//Determine whether a string is empty, blank or contains meaningful characters.
//""       → Empty
//"   "    → Blank
//"Java"   → Contains text
//null     → Null
//
//Practice isEmpty(), isBlank() and null checking.
public class BasicsL1 {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        String str = s.nextLine();
        System.out.println(str);
        System.out.println(str.length());
        System.out.println("first : " + str.charAt(0));
//        System.out.println("8th : " + str.charAt(8));
        int mid = (str.length())/2;
        System.out.println(str.length());
        System.out.println(mid);
        System.out.println("mid : " + str.charAt(mid));
        System.out.println("last : " + str.charAt(str.length()-1));
        System.out.println("traversal :");
        for (int i = 0 ; i<str.length();i++){
            System.out.print(str.charAt(i) + " ");
        }
        System.out.println();
        System.out.println("Char with index :");
        for (int i = 0 ; i<str.length() ; i++){
            System.out.println("index "+i + " = " + str.charAt(i));
        }
        System.out.println("traverse in reverse :");
        for (int i = str.length()-1 ; i>=0 ; i--){
            System.out.print(str.charAt(i) + " ");
        }
        System.out.println();
        System.out.println(str.toUpperCase());
        System.out.println("Joining Strings : ");
        String str2 = s.nextLine();
        String str3 = str.concat(str2);//joining str and str 3 to get str 3
        System.out.println(str3);
        str3 = str3 + " Blaster";
        System.out.println(str3);
        System.out.println("String check : ");
        String str4 = s.nextLine();
        if (str4.isBlank()){
            System.out.println("Blank");
        }
    }
}
