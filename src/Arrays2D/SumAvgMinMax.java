package Arrays2D;

import java.util.Scanner;

public class SumAvgMinMax {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter number of rows : ");
        int row = s.nextInt();
        System.out.println("Enter number of column : ");
        int column = s.nextInt();
        int[][] arr = new int[row][column];
        for (int i = 0 ; i< arr.length ; i++){
            for(int j = 0 ; j<arr[i].length ; j++){
                System.out.println("Enter ["+ i + "][" + j +"] :");
                arr[i][j]=s.nextInt();
            }
        }
        int sum = 0 ;
        for (int i = 0 ; i< arr.length ; i++){
            for(int j = 0 ; j<arr[i].length ; j++){
                sum=sum+arr[i][j];
            }
        }
        System.out.println(sum);
        int min = arr[0][0] ;
        for (int i = 0 ; i< arr.length ; i++){
            for(int j = 0 ; j<arr[i].length ; j++){
                if (min>arr[i][j]){
                    min=arr[i][j];
                }
            }
        }
        System.out.println("Minimum : " + min);
        int max = arr[0][0];
        for (int i = 0 ; i< arr.length ; i++){
            for(int j = 0 ; j<arr[i].length ; j++){
                if (max<arr[i][j]){
                    max=arr[i][j];
                }
            }
        }
        System.out.println("Maximum : " + max);
    }
}
