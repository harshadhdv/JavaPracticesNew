package Strings3;

import java.util.Arrays;

public class CheckAnagramBySorting {
    public static void main(String[] args){
        String str1 = "listen";
        String str2 = "silent";

        //Two strings must have equal lengths to be anagrams.
        if (str1.length() != str2.length()){
            System.out.println("Not an Anagram.");
            return;
        }

        //converting strings to arrays .
        char[] str1arr = str1.toCharArray();
        char[] str2arr = str2.toCharArray();

        //sorting the arrays
        Arrays.sort(str1arr);
        Arrays.sort(str2arr);
        //checking if the arrays are equal or not .
        if(Arrays.equals(str1arr,str2arr)){
            System.out.println("Anagram .");
        }
        else {
            System.out.println("Not an Anagram .");
        }
    }
}
