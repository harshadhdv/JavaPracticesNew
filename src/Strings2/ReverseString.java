package Strings2;

import java.util.Scanner;

//21. Reverse a String
//Input: Programming
//Output: gnimmargorP
//Solve using:
//- String concatenation
//- Character array
//- StringBuilder
//- Two pointers
public class ReverseString {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a string :");
        String str = s.nextLine();
        int ind = 0 ;
        char[] revstr = new char[str.length()];
        for (int i = str.length()-1 ; i>=0 ; i--){
            revstr[ind]=str.charAt(i);
            ind++;
        }
        System.out.println(new String(revstr));
        //String concatenation
        String strrevcon = "";
        for (int i = str.length()-1 ; i>=0 ; i--){
            strrevcon=strrevcon+str.charAt(i);
        }
        System.out.println(strrevcon);
        //StringBuilder
        StringBuilder sb = new StringBuilder();
        for (int i = str.length()-1 ; i>=0 ; i--){
            sb.append(str.charAt(i));
        }
        System.out.println(sb);
        System.out.println(sb.reverse());
        //two pointers
        //1. Convert the String into a character array using str.toCharArray().
        //2. Initialize left = 0 and right = arr.length - 1.
        //3. Run a loop while left < right.
        //4. Swap the characters using a temporary variable.
        //5. Increment left and decrement right.
        //6. Print the resulting character array.
        char[] strchararr = str.toCharArray();
        int left = 0 ;
        int right = str.length()-1;
        while (left<right) {
            char temp = strchararr[left];
            strchararr[left] = strchararr[right];
            strchararr[right] = temp;
            left++;
            right--;

        }
    }
}
