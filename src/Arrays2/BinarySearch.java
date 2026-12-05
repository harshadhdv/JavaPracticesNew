package Arrays2;
//Given a sorted array, find a target using binary search. Return its index or -1.
// Implement both iterative and recursive versions.

public class BinarySearch {
    public static void main(String[] args){
        int[] arr = {10,20,30,40,50,60,70,80,90,100}; //declaring array
        int target = 90 ; //declaring the target

        int low = 0 ; //initialising the low to 0 because indexing starts from 0 .
        int high = arr.length-1; //initialising high as last index .
        int index = -1 ; //initialising index as -1 because -1 (negative indexes) are not allowed in arrays

        while (low <= high){ //looping if low less than or equal to high
            int mid = low + (high - low) / 2 ;//initialising middle index

            if (arr[mid]==target){ //condition = arr[mid] == target
                index = mid ; //if true the index value will change to the current position of the targeted element .
                break; //the loop will break .
            }
            else if (arr[mid]<target) { //condition : the target is larger than middle element of the sorted array .
                low = mid+1 ; //this skips the left side of the sorted array and the low index will be mid +1 because mid is already checked .
            }
            else if (arr[mid]>target) { // condition : the target is smaller than the middle element of the sorted array .
                high = mid-1;//this skips the right side of the sorted array and the high index will be the mid -1 .
            }
            //the loop continues until the target is found or the low is higher than the high .
        }
        if (index != -1){
            System.out.println("Found : " + index);
        }
        else {
            System.out.println("Not Found .");
        }
        
    }
}
