package Methods7;

import java.util.Scanner;

//52. Student Grade Calculator
//Create methods to:
//- Accept marks.
//- Calculate total.
//- Calculate percentage.
//- Calculate grade.
//- Display the final result.
public class GradeCalculator {
    //method to calculate total marks
    static double total(double[]marks){
        double totalm = 0 ;
        for (int i = 0 ; i< marks.length;i++){
            totalm= totalm + marks[i];
        }
        return totalm;
    }
    //method to calculate percentage of marks
    static double percentage(double mark ,double maximum ){
        double percent = (mark/maximum)*100;
        return percent ;
    }
    //method to calculate grade
    static String grade(double percent){
        if (percent>=91&&percent<=100){
            return "A";
        }
        else if (percent>=81&&percent<=90){
            return "B";
        }
        else if (percent>=71&&percent<=80){
            return "C";
        }
        else if (percent>=61&&percent<=70) {
            return "D";
        }
        else if (percent>=51&&percent<=60) {
            return "E";
        }
        else if(percent>=0&&percent<=50){
            return "F";
        }
        else {
            return "Invalid Percentage";
        }
    }
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the number of Subjects :");
        int sub = s.nextInt();
        double[] marks = new double[sub];
        for (int i = 0;i<sub;i++){
            System.out.println("Enter the subjct mark : ");
            marks[i] = s.nextDouble();
        }
        double totalm = total(marks);
        System.out.println("Marks Total : " + totalm);
        double percent =  percentage(totalm,sub*100);
        System.out.println("Percentage is " + percent);
        System.out.println("Grade is : " + grade(percent));
    }
}
