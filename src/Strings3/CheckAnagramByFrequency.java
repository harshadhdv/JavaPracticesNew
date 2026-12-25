package Strings3;

public class CheckAnagramByFrequency {
    public static void main(String[] args){
        String str1 = "listen";
        String str2 = "silent";

        if (str1.length() != str2.length()){
            System.out.println("Not an Anagram.");
            return;
        }
        //Two strings must have equal lengths to be anagrams.
        int[] freq = new int[26];

        for (int i = 0 ; i <str1.length() ; i++){
            //incementing the frequency of the corresponding alphabet using str1.
            freq[str1.charAt(i)-'a']++;
            //decrementing the frequency of the corresponding alphabet using str2.
            freq[str2.charAt(i)-'a']--;
            // Subtracting 'a' converts lowercase characters into indices 0–25.
            // Increment frequencies for str1 and decrement frequencies for str2.
            // If both strings contain identical character frequencies,
            // all elements in the frequency array will become zero.
        }
        //this is based on the numeric unicode value of character
        //| Character | Calculation | Index |
        //| a         | 97 - 97     | 0     |
        //| b         | 98 - 97     | 1     |
        //| e         | 101 - 97    | 4     |
        //| l         | 108 - 97    | 11    |
        //| s         | 115 - 97    | 18    |
        //| z         | 122 - 97    | 25    |
        //if the unicode of the alphabet in freq array is incremented by the char in str1,
        //the char from str2 should decrement the same alphabet from the freq array.
        //this makes the array to come back to 0 (if the alphabets match) .
        for (int j = 0 ; j<freq.length ; j++){
            if (freq[j]!=0){
                System.out.println("Not an Anagram .");
                return;
            }
        }
        System.out.println("Anagram .");
    }
}
//1. Check whether both strings have equal lengths.
//2. Initialize a frequency array of size 26.
//3. Increment frequencies for str1 and decrement for str2.
//4. Check whether every frequency is zero.
//5. If yes, print Anagram. Otherwise, print Not an Anagram.
