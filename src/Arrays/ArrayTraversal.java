package Arrays;

import java.util.Scanner;

//Write separate methods to calculate
// the sum, average, smallest and largest elements of an array.
public class ArrayTraversal {
    static void sum(int[] arr){
        int sumofarray = 0 ;
        for(int i = 0 ; i< arr.length ; i++){
            sumofarray=sumofarray+arr[i];
        }
        System.out.println("Sum : "+sumofarray);
    }
    static void avg(int[] arr){
        int sum = 0 ;
        for(int i = 0 ; i<arr.length ; i++){
            sum= sum+arr[i];
        }
        double avgofarray = sum/arr.length;
        System.out.println("Average : "+avgofarray);
    }
    static void small(int[] arr){
        int smallestofarray = arr[0] ;
        for(int i = 1 ; i < arr.length ; i++){
            if(smallestofarray>arr[i]){
                smallestofarray=arr[i];
            }
        }
        System.out.println("Smallest : "+smallestofarray);
    }
    static void large(int[] arr){
        int lagrest = arr[0];
        for (int i = 1 ; i< arr.length ; i++){
            if(lagrest<arr[i]){
                lagrest=arr[i];
            }
        }
        System.out.println("Largest : "+ lagrest);
    }
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the array length : ");
        int size = s.nextInt();
        int[] numbers = new int[size];
        for (int i = 0 ; i< numbers.length ; i++){
            System.out.println("enter the "+(i+1)+" number :");
            numbers[i]= s.nextInt();
        }
        sum(numbers);
        avg(numbers);
        small(numbers);
        large(numbers);
    }
}
