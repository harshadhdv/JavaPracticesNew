package Methods7;

import java.util.Scanner;

//53. ATM Simulation
//Create methods to:
//- Check account balance.
//- Deposit money.
//- Withdraw money.
//- Display transaction details.
public class ATMSimulator {
    //initializing balance to 0 .
    static double bal = 0 ;
    //Arrays to store transaction history .
    static String[] transactiontypes = new String[100];
    static double[] transactionammounts = new double[100];
    //variable to store number of transactions .
    static int transactioncount = 0 ;

    //method to print or check the current balance
    static double balance(){

        return bal ;
    }
    static void recordTransaction(String type , double ammount){
        transactiontypes[transactioncount] = type;
        transactionammounts[transactioncount] = ammount;
        transactioncount++;
    }
    //method to deposit money(adding money to the bank balance) .
    static void deposit(Scanner s){
        System.out.println("Enter the ammount to deposit :");
        double money = s.nextDouble();
        if (money<=0){
            System.out.println("Invalid Transaction .");
        } else if (transactioncount==transactiontypes.length) {
            System.out.println("Transaction history is full.");

        }
        else {
            bal = bal + money;

            recordTransaction("Deposit", money);
            System.out.println("Money Deposited Successfully .");
            System.out.println("Updated Balance : " + bal);
        }
    }
    //method to withdraw money(subtracting money from the bank balance) .
    static void withdraw(Scanner s){
        System.out.println("Enter ammount to withdraw : ");
        double money = s.nextDouble();
        if(money<=0){
            System.out.println("Invalid transaction .");
        }
        else if (money > bal) {
            System.out.println("Insufficient Balance .");
        } else if (transactioncount==transactiontypes.length) {
            System.out.println("Transaction history is full .");
        }
        else {
            bal = bal-money ;
            recordTransaction("Withdraw" , money);
            System.out.println("Money withdrawn Successfully .");
            System.out.println("Remaining Balance : " + bal);
        }
    }
    //method to display transaction history .
    static void details(){
        System.out.println("\n====== Transaction History ======");
        if (transactioncount==0){
            System.out.println("No transactions available .");
        }
        else{
            for (int i = 0 ; i<transactioncount;i++){
                System.out.println((i+1) + ". " +
                        transactiontypes[i] + ": " +
                        transactionammounts[i]
                );
            }
        }
        System.out.println("===============================");
    }
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
        int opt ;
        do {

            System.out.println("\n===== ATM MENU =====");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Display Transaction History");
            System.out.println("5. Exit");

            System.out.print("\nEnter your option: ");
            opt = s.nextInt();
            switch (opt) {
                case 1:
                    System.out.println("Bank Balance: " + balance());
                    break;
                case 2:
                    deposit(s);
                    break;
                case 3:
                    withdraw(s);
                    break;
                case 4:
                    details();
                    break;
                case 5:
                    System.out.println("Thank you for using our ATM!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        } while (opt != 5);

    }
}
