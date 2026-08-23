public class Main {
    public static void main(String[] args) {
        try {

            Task task = new Task();
            task.start();

        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        }

    }
