package Strings1;

import java.util.Arrays;
import java.util.Scanner;

//19. Count Character Occurrences
//String: banana
//Character: a
//Output:
//Frequency: 3
//Indices: 1, 3, 5
public class CountCharOccur {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter a string : ");
        String str = s.nextLine();
        char ch = 'a' ;
        int count = 0 ;
        //loop to count the character frequency and index array length :
        for (int i = 0 ; i <str.length() ; i++){
            if (str.charAt(i)==ch){
                count ++;
            }
        }
        //creating an array to store indexes :
        int[] arrch = new int[count];
        int ind = 0 ;
        //loop to check and update the index :
        for (int i = 0 ; i < str.length() ; i++){
            if (str.charAt(i)==ch){
                arrch[ind]=i;
                ind++;
            }
        }
        System.out.println("Frequency : "+ count);
        System.out.println("Indexes : " + Arrays.toString(arrch));
    }
}
