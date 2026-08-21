public class Main {
    public static void main(String[] args) {
        try{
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
        }catch(Exception e){
            System.out.println("Invalid Input. please enter a Valid Number.");
        }

    }
}