public class Main {
    public static void main(String[] args) {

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
            }
        }while(choice != 4);
    }
}