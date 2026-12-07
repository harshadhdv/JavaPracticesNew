package Arrays3;
import java.util.Arrays;
//Find the maximum possible sum of a nonempty contiguous subarray. Start with brute force, then optimize to O(n).
// EXAMPLE
//Input: [-2, 1, -3, 4, -1, 2, 1, -5]
//Output: 6
//Subarray: [4, -1, 2, 1]
public class MaximumSubArraySum {
    public static int[] subarray(int[] arr, int start, int stop) {
        int size = stop-start + 1;
        int[] subarr = new int[size];
        for (int i = 0; i < subarr.length; i++) {
            subarr[i]=arr[i+(start)];
        }
        return subarr;
    }
    public static void main(String[] args) {
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5};
        int maxsum = Integer.MIN_VALUE;//assigning the max sum to the least sum
        //initializing for sub array construction .
        int start = -1;
        int stop = -1;
        for (int i = 0; i < arr.length; i++) {
            int sum = 0;//declaring a new sum variable to add each iteration of the sub-array .
            for (int j = i; j < arr.length; j++) {
                sum = sum + arr[j];
                if (maxsum < sum) {//this checks whther the sum is greater than maxsum .
                    maxsum = sum;//asign the sum to maxsum if true .
                    //update the start stop indexes for sub array display .
                    start = i;
                    stop = j;
                }
            }
        }
        System.out.println("Largest Sub-Array Sum : " + maxsum);
        System.out.println("Sub-Array : " + Arrays.toString(subarray(arr, start, stop)));
    }
}
//Algorithm :
//1. Initialize maxSum to Integer.MIN_VALUE.
//2. Use an outer loop to select the starting index of the subarray.
//3. Initialize sum = 0 for every new starting index.
//4. Use an inner loop to extend the subarray.
//5. Add each element to sum.
//6. If sum > maxSum, update maxSum.
//7. Print the maximum sum.