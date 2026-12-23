package Strings2;

import java.util.Scanner;

//22. Check Palindrome
//Input: Malayalam
//Output: Palindrome
//Ignore case differences. Solve without reverse().
public class CheckPalindrome {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str = s.nextLine();
        int left = 0 ;
        int right = str.length()-1 ;
        while(left<right){
            char lch = Character.toLowerCase(str.charAt(left));
            char rch = Character.toLowerCase(str.charAt(right));
            if(lch==rch){
                left++;
                right--;
            }
            else{
                System.out.println("Not a Palindrome .");
                return;
            }
        }
        System.out.println("Palindrome .");
    }
}
