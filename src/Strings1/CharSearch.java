package Strings1;

import java.util.Scanner;

//18. Search for a Character
//Determine whether a given character exists in a string.
public class CharSearch {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str = s.nextLine();
        int target = 'H';
        int first = 0 ;
        int last = 0 ;
        for (int i = 0 ; i < str.length() ; i++){
            if (str.charAt(i)==target){
                if (first==0){
                    first=i;
                }
                if (first!=0){
                    last=i;
                }
            }
        }
        System.out.println("First : " + first);
        System.out.println("Last : " + last);
    }
}
