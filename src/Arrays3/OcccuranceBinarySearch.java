package Arrays3;
//Find the first and last indices of a target in a sorted array containing duplicates. Aim for O(log n) time.
// EXAMPLE
//Input: [1, 2, 2, 2, 3, 4]
//Target: 2
//Output: [1, 3]
public class OcccuranceBinarySearch {
    public static void main(String[] args){
        int[] arr = {8,9,4,6,2,7,3,2,2,1,5};
        //sorting the array first :
        for (int i = 0 ; i< arr.length-1 ; i++){
            int min = i ;
            for (int j = i+1 ; j< arr.length ; j++){
                if(arr[j]<arr[min]){
                    min=j;
                }
            }
            if (min!=i){//just to avoid unnecessary swapping .code works absolutely fine without min!=i .
                int temp = arr[i];
                arr[i]=arr[min];
                arr[min]=temp;
            }
        }
        int first = -1 ;
        int last = -1 ;
        int target = 2 ;
        //perform linear search :
        for (int i = 0 ; i< arr.length;i++){
            if (arr[i]==target){
                if (first==-1){
                    first =  i ;
                }
                last = i ;

            }
        }
        System.out.println("First : " + first);
        System.out.println("Last : " + last);
        for (int num : arr){
            System.out.print(num + " ");
        }
    }
}
