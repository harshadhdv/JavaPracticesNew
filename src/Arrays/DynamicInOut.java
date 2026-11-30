package Arrays;

import java.util.Scanner;

//Ask the user for an array size N.
// Create an int array of that length,
// accept N values,
// print them in reverse index order,
// and display the length.
public class DynamicInOut {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the array  size");
        int size = s.nextInt();
        int[] numbers = new int[size];
        for (int i = 0 ; i< numbers.length ; i++){
            System.out.println("Enter the " + (i+1) + " number ");
            numbers[i]=s.nextInt();
        }
        System.out.println("Reversed Array : ");
        for(int i = numbers.length-1;i>=0;i--){
            System.out.println(numbers[i]);
        }
    }
}
