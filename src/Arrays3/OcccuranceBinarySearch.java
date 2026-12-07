package Arrays3;

public class OcccuranceBinarySearch {
    public static void main(String[] args){
        int[] arr = {8,9,4,6,2,7,3,1,5};
        //sorting the array first :
        for (int i = 0 ; i< arr.length-1 ; i++){
            int min = i ;
            for (int j = i+1 ; j< arr.length ; j++){
                if(arr[j]<arr[min]){
                    min=j;
                }
            }
            if (min!=i){//just to avoid unnecessary swappping .code works absolutely fine without min!=i .
                int temp = arr[i];
                arr[i]=arr[min];
                arr[min]=temp;
            }
        }
//        for (int num : arr){
//            System.out.print(num + " ");
//        }
    }
}
