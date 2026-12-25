package Strings3;
//33. Find Duplicate Characters
//Input: programming
//Output:
//r = 2
//g = 2
//m = 2
public class FindDuplicate {
    public static void main(String[] args){
        String str = "programming" ;
        char[] charr = str.toCharArray();

        for (int i = 0 ; i< charr.length ; i++){
            char ch = charr[i];
            int count = 0 ;
            boolean visited = false;

            for (int k = 0 ; k<i ; k++) {
                if (ch == charr[k]) {
                    visited = true;
                    break;
                }
            }
            if (visited){
                continue;
            }
            for (int j = 0 ; j< charr.length ; j++) {
                if (ch==charr[j]){
                    count++;
                }
            }
            if (count>1){
                System.out.println(ch + " = " + count);
            }
        }
    }
}
//1. Traverse each character in the string.
//2. Skip previously visited characters.
//3. Count its remaining occurrences.
//4. Print the character and frequency if count > 1.
//5. Repeat until the end of the string.