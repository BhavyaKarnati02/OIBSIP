import java.util.Scanner;
class Login{
    public static boolean startLogin(Scanner sc) {
        System.out.println("Enter username: ");
        String username=sc.nextLine();
        System.out.println("Password: ");
        String password=sc.nextLine();
    if(username.equals("Bhavya") && password.equals("1234")){
        System.out.println("Login successful");
        return true;
        }
        else{
            System.out.println("Invalid Credentials");
            return false;
        }
    }
}