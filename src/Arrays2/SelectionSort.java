package Arrays2;

import java.util.Arrays;

//Selection sort repeatedly finds the smallest element from the unsorted array position
//And places it in the correct position .

public class SelectionSort {
    public static void main(String[] args){
        int[] arr = {64,25,12,22,11};
        System.out.println("Selection Sort : ");
        for (int i = 0 ; i< arr.length ; i++){//outer loop for the main index position to change or keep
            int minindex = i ; // copying the main position
            for (int j = i ; j < arr.length ; j++){ //inner loop to check whether the upcoming position is lesser than the current main index position or not
                if (arr[j]< arr[minindex]){ //if the upcoming position is smaller ,
                    minindex = j ; //change the min index(the smallest) to that main position ...loop continues .
                }
            }int temp = arr[i]; //declaring a temp variable and copying the main position data
            arr[i] = arr[minindex]; // changig the main position to the upcoming position if smaller (changed minindex)
            arr[minindex] = temp ; // then copying the main index(previous arr[i]) position to minindex .
        } //the main index position moves to next index after this loop is iterated .
        System.out.println(Arrays.toString(arr));
    }
}
