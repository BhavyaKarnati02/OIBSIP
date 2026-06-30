import java.util.Scanner;

class User{

    String username="admin";

    String password="1234";

    String name="Administrator";

    boolean login(Scanner sc){

        System.out.print("Enter Username: ");
        String user=sc.nextLine();

        System.out.print("Enter Password: ");
        String pass=sc.nextLine();

        if(user.equals(username) && pass.equals(password)){

            System.out.println("\nLogin Successful!");
            System.out.println("Welcome, "+name);

            return true;

        }

        else{

            System.out.println("Invalid Username or Password.");

            return false;

        }

    }

    void updateProfile(Scanner sc){

        System.out.print("Enter New Name: ");

        name=sc.nextLine();

        System.out.println("Profile Updated Successfully.");

        System.out.println("Welcome, "+name);

    }

    void updatePassword(Scanner sc){

        System.out.print("Enter Current Password: ");

        String current=sc.nextLine();

        if(current.equals(password)){

            System.out.print("Enter New Password: ");

            password=sc.nextLine();

            System.out.println("Password Updated Successfully.");

        }

        else{

            System.out.println("Incorrect Current Password.");

        }

    }

}