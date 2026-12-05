package Arrays2;

import java.util.Arrays;

//12. Merge Two Sorted ArraysTwo-pointer technique
//Given two sorted arrays, combine them into a single sorted array without sorting the result afterward.
// EXAMPLE
//A: [1, 4, 7]
//B: [2, 3, 8]
//Output: [1, 2, 3, 4, 7, 8]
public class Merge2Arrays {
    public static void main(String[] args){
        int[] arr1 = {1,4,7};
        int[] arr2 = {2,3,8};
        int[] arr3 = new int[(arr1.length + arr2.length)];
        int i = 0 ;
        int j = 0 ;
        int k = 0 ;
        //copying the elements from arr1 & arr2 to arr3 in a sorted order .
        while (i< arr1.length && j< arr2.length){
            if (arr1[i]<=arr2[j]){ //if the arr[i] less than or equal to arr2[j].
                arr3[k]=arr1[i]; //arr[3] becomes the copy of arr1[i] .
                i++; //arr1 position moves as the number is checked and copied
            }
            else {
                arr3[k]=arr2[j]; //else the arr3[k] becomes the copy of arr2[j]
                j++; //arr2 position moves as the number is checked and copied
            }
            k++; //iteration done and arr3 position moves as the index is filled .till the condition meets the loop happens .
            // the loop stops when i or j becomes 3 (condition : i<arr1.length && j<arr2.length)
        }
        //checking and copying any remaining elements from arr1
        while (i<arr1.length){//here the i value (arr1 position) is checked whether a element missed .
            arr3[k]=arr1[i];//if there (condition : true ) , the arr3[k] becomes the copy of arr1[i].(k value is the position of arr3 index) .
            i++;//arr1 position moves as the number is checked and copied .
            k++;//arr3 position moves as the index is filled .
        }
        //checking & copying any remaining elements from arr2
        while (j< arr2.length){//here the j value (arr2 position) is checked whether a element missed .
            arr3[k]=arr2[j];//if there (condition : true) , the arr3[k] becomes the copy of the arr2[j].(k value is the position of arr3 index).
            j++;//arr2 position moves as the number is checked and copied .
            k++;//arr3 position moves as the index is filled .
        }
        System.out.println(Arrays.toString(arr3));//finally printing the arr3

// Concatination :
//        int[] arr1 = {10,20,30};
//        int[] arr2 = {40,50,60};
//        int[] arr3 = new int[(arr1.length + arr2.length)];
//        for (int i = 0 ; i <arr1.length ; i++){
//            arr3[i]=arr1[i];
//        }
//        for (int i = 0 ; i<arr2.length ; i++){
//            arr3[i+ arr1.length] = arr2[i];
//        }
//        System.out.println(Arrays.toString(arr3));
    }
}
