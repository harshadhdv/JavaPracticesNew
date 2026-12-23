package Strings2;

import java.util.Scanner;

//28. Count Words in a Sentence
//Input: "   Java   is very   powerful   "
//Output: 4
//Solve with and without split().
public class CountWords {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a sentence : ");
        String str = s.nextLine();

        if (str.isBlank()){
            System.out.println("0 words .");
            return;
        }

        //approach 1 : using built-in methods :
        String[] words = str.trim().split("\\s+");
        //In Java, the trim() method removes starting and ending position spaces from a String.
        System.out.println(words.length + " words .");

        //approach 2 : manual counting :
        int count = 0 ;
        // Count the beginning of each word.
        // A new word starts when the current character is not whitespace
        // AND it is either the first character or preceded by whitespace.
        for (int i = 0 ; i <str.length() ; i++){
            if (!Character.isWhitespace(str.charAt(i)) && (i == 0 || Character.isWhitespace(str.charAt(i-1)))){
                //&& has higher precedence than ||
                count++;
            }
        }
        System.out.println(count + " words .");
    }
}
//Whenever you're combining && and ||, explicitly use parentheses to represent your intended logic.
// Don't rely on remembering precedence alone.

//Method	Purpose
//trim()	Removes leading and trailing characters up to U+0020
//strip()	Removes leading and trailing Java whitespace
//stripLeading()	Removes whitespace from the beginning
//stripTrailing()	Removes whitespace from the end
//"replace("" "", """")"	Removes all ordinary spaces
//"replaceAll(""\\s+"", "" "")"	Reduces consecutive regex whitespace to one space