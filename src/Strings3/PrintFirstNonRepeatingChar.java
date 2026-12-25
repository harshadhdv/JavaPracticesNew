package Strings3;
//34. First Non-Repeating Character
//Input: swiss
//Output: w
public class PrintFirstNonRepeatingChar {
    public static void main(String[] args){
        String str = "swiss";

        for (int i = 0 ; i<str.length() ; i++){
            int count = 0 ;
            char ch = str.charAt(i);

            for (int j = 0 ; j < str.length() ; j++){
                if (ch==str.charAt(j)){
                    count++;
                }
                if (count>1){
                    break;
                }
            }
            if (count==1){
                System.out.println(ch);
                return;
            }
        }
        System.out.println("No Non-repeating characters found .");
    }
}
//1. Traverse each character in the string.
//2. Count its occurrences and break if count > 1.
//3. If count == 1, print the character and return.
//4. If traversal completes, print the failure message.
//Time complexity: O(n²) worst case
//Space complexity: O(1)