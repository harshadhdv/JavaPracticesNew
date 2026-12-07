package Arrays2;
//Create the transpose of an R × C matrix by swapping its row and column positions. Support non-square matrices.
// EXAMPLE
//Input:
//1 2 3
//4 5 6
//Output:
//1 4
//2 5
//3 6
public class TransposeMatrix {
    public static void main(String[] args){
        int[][] arr = {
                {1,2,3},
                {4,5,6}};
        int rows = arr.length;//copying arr row size
        int col = arr[0].length;//copying arr col size
        int[][] transpose = new int[col][rows];//declaring an transpose array and
        //copying rows as the column & column as rows .
        for (int i = 0 ; i < rows ; i++){
            for (int j = 0 ; j<col ; j++){
                transpose[j][i]=arr[i][j];//the transpose(col[j]row[i]) will copy the arr(row9[i]col[j]) .
            }
        }
        for (int i = 0 ; i < transpose.length ; i++){
            for (int j = 0 ; j<transpose[i].length ; j++){
                System.out.print(transpose[i][j] + " ");
            }
            System.out.println(" ");
        }


    }
}
