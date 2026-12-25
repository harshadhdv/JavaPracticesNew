package Strings3;
//35. Most Frequently Occurring Character
//Input: banana
//Character: a
//Frequency: 3
public class MostOccuringChar {
    public static void main(String[] args){
        String str = "banana";
        char chmax = ' ';
        int countmax = 0 ;

        //Handle an empty string before entering the loop.
        if (str.isEmpty()) {
            System.out.println("String is empty.");
            return;
        }

        for (int i = 0 ; i<str.length() ; i++){
            char ch = str.charAt(i);
            int count = 0 ;
            boolean visited = false ;

            for (int j = 0 ; j<i ; j++){
                if (ch==str.charAt(j)){
                    visited=true;
                    break;
                }
            }
            if (visited){
                continue;
            }
            for (int k = i ; k <str.length() ; k++){
                if (ch==str.charAt(k)){
                    count++;
                }
            }
            if (countmax<count){
                countmax=count;
                chmax=ch;
            }
        }
        System.out.println("char = " + chmax);
        System.out.println("frequency = " + countmax);
    }
}
//1. Initialize chmax and countmax.
//2. Traverse the string.
//3. Skip previously visited characters.
//4. Count occurrences from the current index.
//5. Update chmax and countmax if the count is greater.
//6. Print the character and maximum frequency.