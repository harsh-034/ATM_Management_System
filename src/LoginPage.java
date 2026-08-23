import java.util.HashMap;
import java.util.Scanner;



public class LoginPage extends Thread{
   private static Scanner sc = new Scanner(System.in);
   private static HashMap<Long, Integer>  login = new HashMap<>();


        public void run () {
            try {
            login.put(1234L, 1234);
            login.put(7204L, 7204);
        System.out.println("<------------------------------Login Your Account ------------------------------->");
        System.out.println("Account No : ");
        Long Account_No = sc.nextLong();
        if (login.containsKey(Account_No)) {
            //Enter Your Pin
            System.out.println("Enter 4 Digit Pin :");
            int pin = sc.nextInt();

            if (login.get(Account_No) == pin) { // login.get(Account_No).equals(pin)) equals(pin) using string
                System.out.println("Login successful");
                sleep(4000);
                Task.task();
            } else {
                System.out.println("Invalid Pin Try agen");
            }

        } else {
            System.out.println("Invalid account No..plz try again");
        }
        }catch(Exception e){
                System.out.println(e.getMessage());
    }
    }


}
