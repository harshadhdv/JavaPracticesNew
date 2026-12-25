package Strings3;
//31. Frequency of Every Character
//Input: programming
//Output:
//p = 1
//r = 2
//o = 1
//g = 2
//a = 1
//m = 2
//i = 1
//n = 1
//Initially solve without HashMap.
public class FrequencyOfChar {
    public static void main(String[] args){
       String str = "programming";
       char[] charr = str.toCharArray();
       //converting the string to character array .

       for(int i = 0 ; i<charr.length ; i++){
           int count = 0 ;

           char ch = charr[i];
           //initializing ch to charr[i] .
           boolean visited = false;
           //declaring visited = false

           //loop to check whether the element is already counted :
           // Skip characters whose frequency has already been printed .
           for (int k = 0 ; k<i ; k++) {
               if (ch == charr[k]) {
                   visited = true;
                   break;
               }
           }
           if(visited==true){
               continue;
               //The continue keyword in Java skips the remaining statements of the current iteration and
               // moves to the next iteration of the loop.
           }

           for (int j = i ; j<charr.length ; j++){
               if (charr[j]==ch){
                   count++;
               }
           }
           System.out.println(ch + " = " + count);
       }
    }
}

//Algorithm – Frequency of Every Character
//Convert the string into a character array.
//Traverse each character using a loop.
//Initialize count = 0 and visited = false.
//Check previous characters for duplicates.
//If already visited, skip using continue.
//Count occurrences from the current index to the end.
//Print the character and its frequency.
//Repeat until the array ends.
//Time complexity: O(n²)
//Space complexity: O(n)