package Arrays;
//Reverse the original array without using another array or built-in reverse methods.EXAMPLE
//Input: [1, 2, 3, 4, 5]
//Output: [5, 4, 3, 2, 1]
public class ReverseInPlace {
    public static void main(String[] args){
        int[] numbers = {10,20,30,40,50};
        int start = 0 ;
        int end = numbers.length-1;
        while (start<end){
            int temp = numbers[start];
            numbers[start]=numbers[end];
            numbers[end]=temp;
            start++;
            end--;
        }
        for (int num : numbers){
            System.out.println(num);
        }
    }
}
