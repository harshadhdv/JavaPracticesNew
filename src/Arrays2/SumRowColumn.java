package Arrays2;

import java.util.Arrays;

//Accept an R × C matrix. Calculate the sum of every row and every column using separate methods.
// EXAMPLE : Matrix:
//1 2 3
//4 5 6
//Row sums: [6, 15]
//Column sums: [5, 7, 9]
public class SumRowColumn {
    public static int[] rowsum(int[][] arr){
        int[] result = new int[arr.length];
        for (int i = 0 ; i <arr.length ; i++){
            int sum = 0 ;
            for (int j = 0 ; j<arr[i].length ; j++){
                sum +=arr[i][j];
            }
            result[i]=sum;
        }
        return result;
    }
    public static int[] columnsum(int[][] arr){
        int[] result = new int[arr.length];
        for (int i = 0 ; i <arr.length ; i++){
            int sum = 0 ;
            for (int j = 0 ; j<arr[i].length ; j++){
                sum +=arr[j][i];
            }
            result[i]=sum;
        }
        return result;
    }
    public static void main(String[] args){
        int[][] arr = {
                {1,2,3},
                {4,5,6},
                {7,8,9}};
        System.out.println(Arrays.toString(rowsum(arr)));
        System.out.println(Arrays.toString(columnsum(arr)));
//
//        for(int i = 0 ; i< arr.length ; i++){
//            int rowsum = 0 ;
//            for (int j = 0 ; j<arr[i].length ; j++){
//                rowsum = rowsum+arr[i][j];
//            }
//            System.out.println(rowsum);
//        }
//        for(int i = 0 ; i< arr.length ; i++){
//            int columnsum = 0 ;
//            for (int j = 0 ; j<arr.length ; j++){
//                columnsum = columnsum+arr[j][i];
//            }
//            System.out.println(columnsum);
//      }
    }
}
