package Task3_ATMInterface;
import java.util.Scanner;

class Bankaccount{
    double balance = 5000;
 }

class ATM{
    void withdraw(Bankaccount account, double withdrawamount)
    {
       if(withdrawamount <=0)
        {
            System.out.println("Invalid amount.");
            System.out.println("-----------------------------------------------");
        }
        else if(withdrawamount > account.balance)
        {
            System.out.println("Transaction Failed!");
            System.out.println("Insufficient Balance!");
            System.out.println("-----------------------------------------------");
        }
        else
        {
            account.balance = account.balance - withdrawamount;
            System.out.println("\nRs." + withdrawamount + " withdrawn successfully.");
            System.out.println("Remaining Balance: Rs." + account.balance);
            System.out.println("-----------------------------------------------");
        } 
    }

    void depositamount(Bankaccount account, double depositamount)
    {
        if(depositamount > 0)
        {
            account.balance = account.balance + depositamount;
            System.out.println("Transaction Successful!");
            System.out.println("Amount Deposited: Rs." + depositamount);
            System.out.println("Updated Balance: " + account.balance + " Rs.");
            System.out.println("-----------------------------------------------");
        }
        else
        {
            System.out.println("Invalid amount.");
            System.out.println("-----------------------------------------------");
        }
    }

    void checkbalance(Bankaccount account)
    {
        System.out.println("\nCurrent Balance: " + account.balance + " Rs.");
        System.out.println("-----------------------------------------------");
    }
}

public class ATMInterface {

    public static void main(String[] args) throws InterruptedException{
        Scanner sc = new Scanner(System.in);
        Bankaccount account = new Bankaccount();
        ATM atm = new ATM();
        int choice;
        System.out.println("=================================================");
        System.out.println("                    ATM INTERFACE                ");
        System.out.println("=================================================");
        System.out.println("Welcome to our ATM!");
        Thread.sleep(3000);
        System.out.println("\nInsert your ATM card.");
        Thread.sleep(5000);
        System.out.println("\nFetching your account....");
        for(int i=0;i<3;i++)
        {
            Thread.sleep(300);
            System.out.println(".");
        }
        System.out.println();
        Thread.sleep(6000);
        System.out.println("\nYour account has been loaded successfully.");
        System.out.println("Initial Balance: Rs."+ account.balance);
        System.out.println("-----------------------------------------------");


        do{
            System.out.println("\n1. Withdraw Money");
            System.out.println("2. Deposit Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");

            System.out.print("\nEnter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("\nEnter amount to withdraw: Rs.");
                    double withdrawamount = sc.nextDouble();
                    atm.withdraw(account, withdrawamount);
                    break;
                case 2:
                    System.out.print("\nEnter amount to deposit: Rs. ");
                    double depositamount = sc.nextDouble();
                    atm.depositamount(account, depositamount);
                    break;
                case 3:
                    atm.checkbalance(account);
                    break;
                case 4:
                    System.out.println("\nThank you for using our ATM !!!");
                    System.out.println("Have a great day!!");
                    break;
                default:
                    System.out.println("\nInvalid choice. Please try again.");
                    break;
            }
        }while(choice != 4);
        sc.close();
    }
}

