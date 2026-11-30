package Arrays;

import java.util.Scanner;

//Ask for a target value. Search the array and display the index of its first occurrence,
// or -1 if it is not found.EXAMPLE
//Array: [15, 25, 35, 45]
//Target: 35
//Output: Index 2
public class LinearSearch {
    public static void main(String[] args){
        int[] numbers = {23,1,45,67,15,4,11,2,5};
        int target = 14;
        int index = -1 ;
        for(int i = 0 ; i< numbers.length ; i++){
            if(numbers[i]==target){
                index = i;
                break;
            }
        }
        if(index==-1){
            System.out.println("Not found .");
        }
        else {
            System.out.println("Found the match in the position : "+ index);
        }
    }
}
