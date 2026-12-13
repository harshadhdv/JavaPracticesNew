package Arrays3;

import java.util.Arrays;

//Create an output array where each position holds the product of every other element. Do not use division. Aim for O(n) time.
// EXAMPLE
//Input: [1, 2, 3, 4]
//Output: [24, 12, 8, 6]
public class ProductExceptSelfIndex {
    public static void main(String[] args){
        int[] arr = {1,2,3,4,};

        int[] arr2 = new int[arr.length] ;
        for (int i = 0 ; i < arr.length ; i++){
            int product = 1 ;
            for (int j = 0 ; j<arr.length ; j++){
                if(j!=i){
                    product=product*arr[j];
                }
            }
            arr2[i]=product;
        }
        System.out.println(Arrays.toString(arr2));
    }
}
