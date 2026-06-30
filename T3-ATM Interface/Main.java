import java.util.Scanner;

class Main{

    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);

        ATM atm=new ATM();

        int choice;

        double amount;

        boolean isRunning=true;

        do{

            System.out.println("\n===================================");
            System.out.println("          ATM INTERFACE");
            System.out.println("===================================");
            System.out.println("1. CHECK BALANCE");
            System.out.println("2. DEPOSIT");
            System.out.println("3. WITHDRAW");
            System.out.println("4. TRANSACTION HISTORY");
            System.out.println("5. EXIT");
            System.out.println("===================================");
            System.out.print("Enter your choice: ");

            choice=sc.nextInt();

            switch(choice){

                case 1:

                    atm.checkBalance();

                    break;

                case 2:

                    System.out.print("Enter amount to deposit: ");

                    amount=sc.nextDouble();

                    atm.deposit(amount);

                    break;

                case 3:

                    System.out.print("Enter amount to withdraw: ");

                    amount=sc.nextDouble();

                    atm.withdraw(amount);

                    break;

                case 4:

                    atm.transactionHistory();

                    break;

                case 5:

                    isRunning=false;

                    System.out.println("\n===================================");

                    System.out.println("Thank You For Using ATM Interface");

                    System.out.println("Have A Great Day!");

                    System.out.println("===================================");

                    break;

                default:

                    System.out.println("Invalid choice! Please enter a number between 1 and 5.");

            }

        }while(isRunning);

        sc.close();

    }

}