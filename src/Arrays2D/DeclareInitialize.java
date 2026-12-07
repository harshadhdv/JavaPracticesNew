package Arrays2D;
//Declaration and initialization
//[x] Indexing and accessing elements
//Nested loop traversal
public class DeclareInitialize {
    public static void main(String[] args){
        int[][] arr = {
                {1,2,3},
                {4,5,6},
                {7,8,9}};
        for (int i = 0 ; i <arr.length ; i++){
            for (int j = 0 ; j<arr[i].length ; j++){
                System.out.print("[" + i + "][" + j + "] " + arr[i][j]);
            }
            System.out.println("");
        }
        System.out.println(arr[2][2]);
        System.out.println(arr[0][1]);
        System.out.println(arr[1][0]);
        System.out.println(arr[2][0]);
        System.out.println(arr[0][2]);
        System.out.println(arr[2][1]);
    }
}
