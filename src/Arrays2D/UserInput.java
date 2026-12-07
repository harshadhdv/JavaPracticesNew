package Arrays2D;

import java.util.Scanner;

public class UserInput {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter number of rows :");
        int rows = s.nextInt();
        System.out.println("Enter number of columns : ");
        int column = s.nextInt();
        int[][] arr = new int[rows][column];
        for (int i = 0 ; i<rows ; i++){
            for (int j = 0 ; j<column ; j++){
                System.out.println("Enter ["+i+"]["+j+"]");
                arr[i][j] = s.nextInt();
            }
        }
        for (int i = 0 ; i < arr.length ; i++){
            for(int j = 0 ; j<arr[i].length ; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println("");
        }
    }
}
