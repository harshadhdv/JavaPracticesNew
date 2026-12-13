package Arrays3;

import java.util.Arrays;

//Find the length of the longest contiguous subarray whose sum equals K. Your algorithm must also handle negative numbers.
// EXAMPLE
//Input: [1, -1, 5, -2, 3]
//K: 3
//Output: 4
public class SubarraySumK {
    //method to create a subarray from the start index to stop index .
    public static int[] subarr(int[] arr , int start , int stop){
        int size = (stop - start)+1;
        int[] subarray = new int[size];
        for (int i = 0 ; i<subarray.length ;i++){
            subarray[i]=arr[i+start];
        }
        return subarray;
    }
    public static void main(String[] args){
        int[] arr = {1,-1,5,-2,3};
        int k = 3 ;
        int start = -1;
        int stop = -1;
        int maxlength = 0 ;
        for (int i = 0 ; i < arr.length ; i++){
            int sum = 0 ;
            for (int j = i ; j< arr.length ; j++){
                sum = sum+ arr[j];
                if(sum==k){
                    int length = j-i+1;
                    if (length>maxlength){
                        maxlength=length;
                        start = i;
                        stop = j;
                    }
                }
            }
        }
        if (maxlength>0){
            System.out.println("Longest Sub-Array : ");
            System.out.println(Arrays.toString(subarr(arr,start,stop)));
            System.out.println("Maximum length : "+maxlength);
        }
        else {
            System.out.println("No SubArray Found .");
        }
    }
}
