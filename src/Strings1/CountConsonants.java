package Strings1;

import java.util.Scanner;

//12. Count Consonants
//Input: Education
//Output: 4
//Ignore numbers, spaces and special characters.
//Consonants is basically deleting the vowels in the word and counting the remaining :
public class CountConsonants {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a String : ");
        String str = s.nextLine();
        int count = 0 ;
        for (int i = 0 ; i<str.length() ; i++){
            char ch = Character.toLowerCase(str.charAt(i));
            //converting the each charector inside the loop for time complexity .
            if (ch>='a'&&ch<='z'){
                if (ch!='a' && ch!='e'&& ch!='i' && ch!='o' && ch!='u'){
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}
