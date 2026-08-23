public class Task extends Thread {
    public void run(){
        System.out.println("<------------------------------Welcome To ATM------------------------------->");
        int choice;
        do{
            AtmFunction.display();
            choice = AtmFunction.input.nextInt();
            switch (choice){
                case 1:AtmFunction.checkBalance();
                    break;
                case 2:AtmFunction.addBalance();
                    break;
                case 3:AtmFunction.debitBalance();
                    break;
                case 4:AtmFunction.exit();
                    break;
                default:
                    System.out.println("Enter Right Number Enter.....?");
            }
        }while(choice != 4);

    }
}
