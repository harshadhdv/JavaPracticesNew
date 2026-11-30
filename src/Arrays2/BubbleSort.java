package Arrays2;

import java.util.Arrays;

//Implement bubble sort and selection sort as separate methods. Sort without Arrays.sort() and compare their behavior.
//EXAMPLE
//Input: [64, 25, 12, 22, 11]
//Output: [11, 12, 22, 25, 64]
public class BubbleSort {
    public static void main(String[] args) {
        int[] arr = {64, 25, 12, 22, 11};
        //bubble sort :
        System.out.println("Bubble Sort : ");
        for (int i = 0; i < arr.length; i++) {               //creating for outer loop
            for (int j = 0; j < arr.length; j++) {          //creating for inner loop
                if (arr[i] < arr[j]) {                           //if the i (first element) is larger than the j (next element)
                    int temp = arr[i];                       //creating a temporary variable .
                    arr[i] = arr[j];                         //copying the arr[j](smaller) to the arr[i]
                    arr[j] = temp;                          //copying the arr[i] (larger)(which is stored in temp to arr[j]
                    //basically its swapping its positions .
//                    System.out.println("iteration : " + j);
//                    System.out.println(arr[i] +" i <-> j " + (arr[j]));
//                    System.out.println(Arrays.toString(arr));
                } else {
//                    System.out.print("no change " + i + " i<>j " + j);
//                    System.out.println(Arrays.toString( arr));
                }
            }
        }
//        for (int num : arr){
        System.out.println(Arrays.toString(arr));
//        }
    }
}
