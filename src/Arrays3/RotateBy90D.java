package Arrays3;
//Rotate an N × N matrix 90° clockwise, modifying it in place without allocating another matrix.
// EXAMPLE
//Input:
//1 2 3
//4 5 6
//7 8 9
//Output:
//7 4 1
//8 5 2
//9 6 3
public class RotateBy90D {
    public static void main(String[] args){
        int[][] arr = {
                {1,2,3,4},
                {5,6,7,8},
                {9,10,11,12},
                {13,14,15,16}};

        //transpose the matrix .
        for (int i = 0 ; i < arr.length ; i++){
            for (int j = i+1 ; j < arr[i].length ; j++){
                int temp = arr[i][j];
                arr[i][j] = arr[j][i];
                arr[j][i] = temp;

            }
        }

        //now reverse each row .
        for (int i = 0 ; i < arr.length ; i++){
            int left = 0 ;
            int right = arr[i].length-1;
            while(left<right){
                int temp = arr[i][left] ;
                arr[i][left]=arr[i][right] ;
                arr[i][right] = temp ;
                left++;
                right--;

            }
        }

        for (int i = 0 ; i < arr.length ; i++){
            for (int j = 0 ; j<arr[i].length ; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
