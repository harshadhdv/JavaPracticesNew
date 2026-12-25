package Strings3;
//36. Check Anagrams
//String 1: listen
//String 2: silent
//Output: Anagram
//Solve using sorting and frequency arrays.
public class CheckAnagram {
    public static void main(String[] args){
        String str1 = "listen";
        String str2 = "silent";

        //Two strings must have equal lengths to be anagrams.
        if (str1.length()!=str2.length()){
            System.out.println("Not an Anagram .");
            return;
        }
        char[] str2arr = str2.toCharArray();

        for (int i = 0 ; i<str1.length() ; i++){
            char ch = str1.charAt(i);
            for (int j = 0 ; j<str2arr.length ; j++){
                if (ch== str2arr[j]){
                    str2arr[j]='\0';
                    break;
                }
            }
        }
        for (int k = 0 ; k< str2arr.length ; k++){
            if(str2arr[k]!='\0'){
                System.out.println("Not an Anagram .");
                return;
            }
        }
        System.out.println("Anagram .");
    }
}
//1. Check whether both strings have equal lengths.
//2. Convert the second string into a character array.
//3. Traverse the first string and search for each character in the array.
//4. Replace each matched character with '\0' and break.
//5. If any unmatched character remains, print Not an Anagram.
//6. Otherwise, print Anagram.