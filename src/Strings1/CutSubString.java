package Strings1;

import java.util.Scanner;

//20. Extract a Substring
//Accept a string, starting index and ending index.
//String: Programming
//Start: 3
//End: 7
//Output: gram
//Solve using substring() and manually using a loop.
public class CutSubString {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str = s.nextLine();
        System.out.println("Enter start : ");
        int start = s.nextInt();
        System.out.println("Enter end : ");
        int end = s.nextInt();

        if (start<0 || end>str.length() || start>end){
            System.out.println("Invalid Index ");
            return;
        }
        //built in substring() method .
        System.out.println("Built-in : "+ str.substring(start,end));
        //manual method to substring
        int sublen = end-start;
        //find sub string length by end - start .
        char[] substr = new char[sublen];
        //creating a character array first .
        int ind = 0 ;
        for (int i = start ; i < end ; i++){
            substr[ind]=str.charAt(i);
            ind++;
        }
        System.out.println("Manual : " + new String(substr));
        //converting the character array to string by inheritance .
    }
}
