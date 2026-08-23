public class Main {
    public static void main(String[] args) {
        try {
           LoginPage login = new LoginPage();
           login.start();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        }

    }
