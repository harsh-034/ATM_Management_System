import java.util.ArrayList;
import java.util.Scanner;

public class AtmFunction {

    public static Scanner input = new Scanner(System.in);
   public static Record record = new Record();
   //display
    public static void display(){
        System.out.println("1) Check Balance ");
        System.out.println("2) Credit amount.");
        System.out.println("3) Debit amount.");
        System.out.println("4) Exit.");
        System.out.println("Plz Enter Your choice Number :");
    }

    //Check Balance
    public static void checkBalance(){
        System.out.println("Your Total amount :"+record.getBalance());
    }

    //Add Balance
    public static void addBalance(){
        System.out.println("Enter Your Amount :");
        int addBalance = input.nextInt();
        int totalBalance = record.getBalance()+addBalance;
        record.setBalance(totalBalance);
    }

    //Debit your amount
    public static void debitBalance(){
        System.out.println("Enter debit  amount :");
        int debitAmount = input.nextInt();
        int avbAmount = record.getBalance() - debitAmount;
        record.setBalance(avbAmount);
    }

    //Exit
    public static void exit(){
        System.out.println("Thanks For Visit");
    }



}
