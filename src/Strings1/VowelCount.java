package Strings1;

import java.util.Scanner;

// Count Vowels

public class VowelCount {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        String str = s.nextLine();

        int count = 0 ;
        for (int i = 0 ; i<str.length() ; i++){
            char ch = Character.toLowerCase(str.charAt(i));
            //Character.toLowerCase()converts the char to lowercase without creating an additional string.
            if (ch=='a' || ch=='e'|| ch=='i' || ch=='o' || ch=='u'){
                //|| checks whether the character matches any of the five vowels.
                count++;
            }
        }
        System.out.println("count : " + count);
    }
}
