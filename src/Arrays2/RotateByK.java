package Arrays2;

import java.util.Arrays;

//Rotate an array K steps to the right. First use a temporary array; then attempt an O(1) extra-space solution.
//EXAMPLE : Array: [1, 2, 3, 4, 5]
//K: 2
//Output: [4, 5, 1, 2, 3]
public class RotateByK {
    public static void main(String[] args){
        int[] arr = {1,2,3,4,5} ;
        int k = 2;
        int[] arr2 = new int[arr.length];
        //original array - k = 2 ;
        for(int i = 0 ; i <arr.length ; i++){
            //i + k moves the current index two positions to the right.
            //% arr.length wraps the index back to the beginning when it exceeds the array boundary.
            int newindex =(i + k)%arr.length;
            //this line moves the current index to k index forward or backward .
            //(0 + 2) % 5 = 2
            //(1 + 2) % 5 = 3
            //(2 + 2) % 5 = 4
            //(3 + 2) % 5 = 0
            //(4 + 2) % 5 = 1
            //%arr.length is used to avoid the unnecessary rotations of the array
            arr2[newindex]= arr[i];
        }
        //copying from arr2 to arr
        for(int i = 0 ; i< arr.length; i++){
            arr[i]=arr2[i];
        }
        System.out.println(Arrays.toString(arr));
    }
}
