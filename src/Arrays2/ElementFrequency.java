package Arrays2;
//Count the occurrences of each distinct element. Print each number's frequency only once, without HashMap.
//EXAMPLE : Input: [2, 3, 2, 5, 3, 2]
//2 → 3 times
//3 → 2 times
//5 → 1 time
public class ElementFrequency {
    public static void main(String[] args){
        int[] arr = {2,3,5,2,2,5,3,6,4,};
        int del = Integer.MIN_VALUE;
        for(int i = 0 ; i< arr.length ; i++){
            int count = 0 ;
            if (arr[i]!=del){
                int copy = arr[i];
                for (int k = 0 ; k< arr.length ; k++) {
                    if (arr[k] == copy) {
                        count++;
                        arr[k] = del;

                    }
                }System.out.println(copy + " --> " + count + " time(s) .");
            }
        }
    }
}
