package Methods7;
//54. Menu-Driven Calculator
//Create a calculator using:
//- Method overloading.
//- Static methods.
//- Return values.
//- Parameters.
//- A menu-driven switch statement.

import java.util.Scanner;

//A calculator contains add , sub , multiply , divide ;
public class MenuCalculator {

    static double number = 0 ;

    //method to add numbers
    static double add(double a, double b){
        return a+b;
    }
    static double add(double a, double b, double c) {
        return a + b + c;
    }

    //method to sub numbers
    static double sub(double a, double b){
        return a-b;
    }
    //method to mulitply numbers
    static double multiply(double a, double b){
        return a*b;
    }
    //method to divide numbers
    static double divide(double a, double b){
        return a/b;
    }
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        String opt = " ";
        do {
            System.out.println("==========Enter an method : + , - , * , / , x(close) .===========");
            opt = s.next();
        }
        while (opt!="x");{
            switch (opt) {

                case "+":
                    System.out.print("Enter first number: ");
                    double a1 = s.nextDouble();

                    System.out.print("Enter second number: ");
                    double b1 = s.nextDouble();

                    System.out.println("Result: " + add(a1, b1));
                    break;

                case "-":
                    System.out.print("Enter first number: ");
                    double a2 = s.nextDouble();

                    System.out.print("Enter second number: ");
                    double b2 = s.nextDouble();

                    System.out.println("Result: " + sub(a2, b2));
                    break;

                case "*":
                    System.out.print("Enter first number: ");
                    double a3 = s.nextDouble();

                    System.out.print("Enter second number: ");
                    double b3 = s.nextDouble();
                    System.out.println("Result: " + multiply(a3, b3));
                    break;

                case "/":
                    System.out.print("Enter first number: ");
                    double a4 = s.nextDouble();

                    System.out.print("Enter second number: ");
                    double b4 = s.nextDouble();

                    System.out.println("Result: " + divide(a4, b4));
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (true);

    }
}
