package Strings3;
//32. Remove Duplicate Characters
//Input: programming
//Output: progamin
public class RemoveDuplChar {
    public static void main(String[] args){
        String str = "programming";
        char[] charr = str.toCharArray();
        //copying the string to a character array .

        for (int i = 0 ; i< charr.length ; i++){
            char ch = charr[i];
            boolean visited = false ;
            for (int j = 0 ; j<i ; j++){
                if(ch==charr[j]){
                    visited = true;
                    break;
                }
            }
            if (!visited){
                System.out.print(ch);
            }
        }
    }
}
//Shortest algorithm — Remove Duplicate Characters
//1. Read the input string.
//2. Traverse each character using a loop.
//3. Check whether the character has appeared before the current index.
//4. If already encountered, skip it.
//5. Otherwise, print the character.
//6. Repeat until the end of the string.
//Time complexity: O(n²)
//Space complexity: O(n) using a character array.