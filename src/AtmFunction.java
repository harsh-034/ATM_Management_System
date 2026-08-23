import java.util.InputMismatchException;
import java.util.Scanner;

public class AtmFunction {

    public static Scanner input = new Scanner(System.in);
    public static Record record = new Record();

   //display
    public static void display(){
        System.out.println("1) Check Balance ");
        System.out.println("2) Deposit Money");
        System.out.println("3) Withdraw amount.");
        System.out.println("4) Exit.");
        System.out.println("Plz Enter Your choice Number :");
    }

    //Check Balance
    public static void checkBalance(){
        System.out.println("Your Total amount :"+record.getBalance());
    }

    //Add Balance
    public static void addBalance(){
       try{
           System.out.println("Enter Your Amount :");
           int addBalance = input.nextInt();
           if(addBalance >= 0) {
               int totalBalance = record.getBalance() + addBalance;
               record.setBalance(totalBalance);
           }else{
               System.out.println("Invalid Input....?");
           }
       }catch(InputMismatchException e){
           System.out.println("Invalid Input. please enter a Valid Number."+e.getMessage());

       }
    }
    //Debit your amount
    public static void debitBalance(){
        try{
            System.out.println("Enter debit  amount :");
            int debitAmount = input.nextInt();
            if(debitAmount <= record.getBalance()){
                int avbAmount = record.getBalance() - debitAmount;
                record.setBalance(avbAmount);
            }else{
                System.out.println("Transaction Declined : Insufficient balance. ");
            }
        }catch(Exception e){
            System.out.println("Invalid Input. please enter a Valid Number.");
        }


    }
    //Exit
    public static void exit(){
        System.out.println("Thanks For Visit");
    }


}
