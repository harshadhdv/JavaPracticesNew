package Arrays;

import java.util.Scanner;

//Find the second largest distinct number
//without sorting or creating another array.
// Handle arrays where no second distinct value exists
public class SecondLargest {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the size : ");
        int size = s.nextInt();
        int[] numbers = new int[size];
        for (int i = 0 ; i<numbers.length ; i++){
            System.out.println("Enter the "+ (i+1)+" number");
            numbers[i]=s.nextInt();
        }
        int large = numbers[0];
        int secondlarge = Integer.MIN_VALUE;
        //Integer.MIN_VALUE represents the smallest possible integer in Java, which is -2147483648.
        //Initializing secondlarge to 0 would cause problems when all array elements are negative.
        boolean found = false;
        for(int i = 0 ; i<numbers.length ; i++){
            if(large<numbers[i]){
                large=numbers[i];
            }
        }
        for (int i = 0 ; i<numbers.length ; i++){
            if(numbers[i]!=large){//conditioning the largest number to avoid its entrance to the array traversal .
                if((found==false) || numbers[i]>secondlarge){
                    secondlarge = numbers[i];
                    found = true;
                }
            }
        }
        if (found==true){
            System.out.println("Second largest : "+ secondlarge);
        }
        else {
            System.out.println("No second distinct number exists .");
        }
    }
}
