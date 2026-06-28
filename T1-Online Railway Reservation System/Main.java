import java.util.Scanner;

class Main{
    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);

        boolean isLoggedIn=false;
        boolean hasReserved=false;
        boolean isCancelled=false;

        Passenger passenger=new Passenger();

        int choice;

        do{

            System.out.println("\n=================================================");
            System.out.println("      ONLINE RAILWAY RESERVATION SYSTEM");
            System.out.println("=================================================");
            System.out.println("1. Login");
            System.out.println("2. Reservation");
            System.out.println("3. Cancellation");
            System.out.println("4. Logout");
            System.out.println("5. Exit");
            System.out.println("=================================================");
            System.out.print("Enter your choice: ");

            choice=sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1:
                    if(isLoggedIn){
                        System.out.println("You are already logged in.");
                    }
                    else{
                        System.out.println("\n=================================");
                        System.out.println("          LOGIN MODULE");
                        System.out.println("=================================");
                        isLoggedIn=Login.startLogin(sc);
                    }
                    break;
                case 2:
                    if(isLoggedIn){
                        System.out.println("\n=================================");
                        System.out.println("      RESERVATION MODULE");
                        System.out.println("=================================");
                        hasReserved=Reservation.startReservation(sc,passenger);
                    }
                    else{
                        System.out.println("Access Denied! Please login first.");
                    }
                    break;
                case 3:
                    System.out.println("\n=================================");
                    System.out.println("      CANCELLATION MODULE");
                    System.out.println("=================================");
                    if(isLoggedIn){
                        if(hasReserved){
                            isCancelled=Cancellation.startCancellation(sc,passenger);
                            if(isCancelled){
                                hasReserved=false;
                                System.out.println("Ticket cancelled successfully.");
                            }
                        }
                        else{
                            System.out.println("No active reservation found.");
                        }
                    }
                    else{
                        System.out.println("Access Denied! Please login first.");
                    }
                    break;
                case 4:
                    if(isLoggedIn){
                        isLoggedIn=false;
                        System.out.println("Session closed successfully.");
                    }
                    else{
                        System.out.println("No active session found.");
                    }
                    break;
                case 5:
                    System.out.println("======================================");
                    System.out.println("Thank you for using our system.");
                    System.out.println("We wish you a pleasant journey.");
                    System.out.println("======================================");
                    break;
                default:
                    System.out.println("Invalid choice! Please enter a number between 1 and 5.");
            }
            System.out.println();
        }while(choice!=5);
        sc.close();
    }
}