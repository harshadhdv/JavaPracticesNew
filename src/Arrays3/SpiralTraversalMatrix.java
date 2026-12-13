package Arrays3;
//20. Spiral Matrix TraversalMatrix boundaries and traversal
//Print a rectangular 2D matrix in clockwise spiral order without visiting the same element twice.
// EXAMPLE
//Input:
//1 2 3
//4 5 6
//7 8 9
//Output: [1, 2, 3, 6, 9, 8, 7, 4, 5]
public class SpiralTraversalMatrix {
    public static void main(String[] args){
        int[][] arr = {
                {1,2,3},
                {4,5,6},
                {7,8,9}};
        int top = 0 ;
        int bottom = arr.length-1 ;
        int left = 0 ;
        int right = arr[0].length-1 ;
        while (top <= bottom && left <= right){
            //left to right :
            for (int j = left ; j <= right ; j++){ //j for no confusion in array indexing .
                System.out.print(arr[top][j] + " ");
            }
            top++;//never forget to increment or the while loop will not stop .
            // Exclude the already visited top row.

            //top to bottom :
            for (int i = top ; i <= bottom ; i++){
                System.out.print(arr[i][right] + " ");
            }
            right--;//never forget to decrement or the while loop will not stop .
            // Exclude the already visited right column.

            //right to left :
            if (top<=bottom){
                for (int j = right ; j>=left ; j--){
                    System.out.print(arr[bottom][j] + " ");
                }
                bottom--;
                // Exclude the already visited bottom row.
            }

            //bottom to top :
            if (left<=right){
                for (int i = bottom ; i>=top ; i--){
                    System.out.print(arr[i][left] + " ");
                }
                left++;
                // Exclude the already visited left column.
            }
        }
    }
}
