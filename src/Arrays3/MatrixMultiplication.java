package Arrays3;
//21. Matrix MultiplicationNested loops and matrix dimensions
//Multiply an R × K matrix by a K × C matrix. Check whether multiplication is valid and calculate the result.
// EXAMPLE
//A:    B:
//1 2   5 6
//3 4   7 8
//Output:
//19 22
//43 50
public class MatrixMultiplication {
    public static void main(String[] args){
        int[][] arrA = {
                {1,2},
                {3,4}};
        int[][] arrB = {
                {5,6},
                {7,8}};

        //warning :
        if (arrA[0].length != arrB.length) {
            System.out.println("Matrix multiplication is not possible.");
            return;
        }

        int[][] axb = new int[arrA.length][arrB[0].length];//creating a third matrix .
        //simple multiplication without loops :

//        axb[0][0]=(arrA[0][0]*arrB[0][0])+(arrA[0][1]*arrB[1][0]);
//        axb[0][1]=(arrA[0][0]*arrB[0][1])+(arrA[0][1]*arrB[1][1]);
//        axb[1][0]=(arrA[1][0]*arrB[0][0])+(arrA[1][1]*arrB[1][0]);
//        axb[1][1]=(arrA[1][0]*arrB[0][1])+(arrA[1][1]*arrB[1][1]);

        for (int i = 0 ; i <arrA.length ; i++){
            for (int j = 0 ; j < arrB[0].length ; j++){
                for (int k = 0 ; k<arrA[0].length ; k++){
                    axb[i][j]+=arrA[i][k]*arrB[k][j];
                }
//                System.out.println(axb[i][j]);
            }
        }
        //Printing the multiplied matrix :
        for (int i = 0 ; i< axb.length ; i++){
            for (int j = 0 ;j <  axb[i].length ; j++){
                System.out.print(axb[i][j] + " ");
            }
            System.out.println();
        }
    }

}

//Algorithm: Matrix Multiplication :
//1. Initialize matrices A and B.
//2. Check whether the number of columns in A equals the number of rows in B. If not, terminate the program.
//3. Create a result matrix axb with the rows of A and columns of B.
//4. Using three nested loops:
//   - i — Traverse the rows of A.
//   - j — Traverse the columns of B.
//   - k — Multiply and accumulate corresponding elements using:
//     axb[i][j] += arrA[i][k] * arrB[k][j];
//5. Print the resultant matrix using two nested loops.