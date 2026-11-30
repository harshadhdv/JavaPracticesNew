package Arrays;

public class ArraysReferenceCopy {
    public static void main(String[] args) {
        int[] arr1 = {10, 20, 30, 40, 50};
        int[] arr2 = new int[arr1.length];//independent copy
        for (int i = 0; i < arr1.length; i++){
            arr2[i] = arr1[i];
        }
        int[] arr3 = arr1;//assigned reference copy
        arr1[1]=4114;//also changes in arr3 but not in arr2
        arr3[4]=1502;//also changes in arr1 but not in arr2

        System.out.println("arr1 : ");
        for (int num : arr1){
            System.out.println(num);
        }
        System.out.println("arr2");
        for(int num : arr2){
            System.out.println(num);
        }
        System.out.println("arr3");
        for(int num : arr3){
            System.out.println(num);
        }//check the outputs
    }
}
