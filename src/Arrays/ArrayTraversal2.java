package Arrays;

import java.util.Scanner;

//Count how many array elements are even, odd, positive, negative and zero.
public class ArrayTraversal2 {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the array length : ");
        int size = s.nextInt();
        int[] numbers = new int[size];
        for (int i = 0 ; i< numbers.length ; i++){
            System.out.println("Enter the  "+ (i+1)+" number :");
            numbers[i]=s.nextInt();
        }
        int even = 0;
        int odd = 0;
        int positive = 0;
        int negative = 0;
        int zero = 0 ;
        for(int i = 0 ; i<numbers.length ; i++){
            if(numbers[i]%2==0){
                even++;
            }
            else if (numbers[i]%2!=0) {
                odd++;

            }
        }
        for (int i = 0 ; i<numbers.length ; i++){
            if(numbers[i]>0){
                positive++;
            }
            else if(numbers[i]<0){
                negative++;
            }
            else{
                zero++;
            }
        }
        System.out.println("Even :"+even);
        System.out.println("Odd :"+odd);
        System.out.println("Positive :"+positive);
        System.out.println("Ngative :"+negative);
        System.out.println("Zero : "+zero);

    }
}
