package Arrays2D;

public class TraversalRowColumn {
    public static void main(String[] args){
        int[][] arr= {
                {1,2,3},
                {4,5,6},
                {7,8,9}};
        //row vise traversal :
        System.out.println("Row vise traversal : ");
        for (int i = 0 ; i < arr.length ; i++){
            for (int j = 0 ; j<arr[i].length ; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println(" ");
        }
        //column vise traversal :
        System.out.println("Column vise traversal : ");
        for (int i = 0 ; i< arr.length ; i++){
            for (int j = 0 ; j<arr[i].length ; j++){
                System.out.print(arr[j][i] + " ");
            }
            System.out.println("");
        }
    }
}
