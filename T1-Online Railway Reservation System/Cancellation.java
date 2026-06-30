import java.util.Scanner;

class Cancellation{
    public static boolean startCancellation(Scanner sc,Passenger passenger) {
        System.out.println("Enter the PNR number");
        String PNRC=sc.nextLine();
        if(PNRC.equals(passenger.PNR)){
            System.out.println("PNR : " + passenger.PNR);
            System.out.println("Passenger Name : " + passenger.passengerName);
            System.out.println("Age            : " + passenger.age);
            System.out.println("Train Number   : " + passenger.trainNumber);
            System.out.println("Class Type     : " + passenger.classType);
            System.out.println("Date Of Journey: " + passenger.dateOfJourney);
            System.out.println("From           : " + passenger.from);
            System.out.println("To             : " + passenger.to);
        }else{
            System.out.println("Invalid PNR number");
            return false;
        }
        System.out.println("Do you want to confirm cancellation? (Y/N)");
        char confirm=sc.nextLine().charAt(0);
        if(confirm=='Y'||confirm=='y'){
            passenger.PNR=null;
            passenger.passengerName=null;
            passenger.age=0;
            passenger.trainNumber=null;
            passenger.trainName=null;
            passenger.classType=null;
            passenger.dateOfJourney=null;
            passenger.from=null;
            passenger.to=null;
            //System.out.println("Ticket cancelled");
            return true;
        }
        else{
            System.out.println("Cancellation aborted");
            return false;
        }
    }
}