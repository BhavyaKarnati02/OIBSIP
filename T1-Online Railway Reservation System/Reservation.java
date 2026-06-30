import java.util.Scanner;

class Reservation {
    static int pnrCounter = 2026001;
    public static boolean startReservation(Scanner sc, Passenger passenger) {
        passenger.PNR = String.valueOf(pnrCounter);
        pnrCounter++;
        System.out.println("Enter passenger name: ");
        passenger.passengerName = sc.nextLine();
        while(passenger.passengerName.trim().isEmpty()){
                System.out.println("Invalid name");
                System.out.println("Enter passenger name: ");
                passenger.passengerName = sc.nextLine();
        }

        System.out.println("Enter age: ");
        passenger.age = sc.nextInt();
        while(passenger.age<1 || passenger.age>120){
            System.out.println("Invalid age");
            System.out.println("Enter age: ");
            passenger.age = sc.nextInt();
        }
        sc.nextLine();

        System.out.println("Enter Train Number: ");
        passenger.trainNumber = sc.nextLine();

        switch(passenger.trainNumber){
            case "12760": 
            passenger.trainName="Guntur Express";
            break;
            case "12841":
                passenger.trainName= "Godavari Express";
                break;
            case "12603": 
            passenger.trainName="Chennai Mail";
            break;

            case "12627": 
            passenger.trainName="Karnataka Express";
            break;


            case "12723": 
            passenger.trainName="Telangana Express";
            break;


            default: 
           System.out.println("Unknown Train Number.");
           System.out.println("Reservation cannot continue.");
        }

        System.out.println("Enter Class Type: ");
        passenger.classType = sc.nextLine();
        while(!(passenger.classType.equalsIgnoreCase("AC")|| passenger.classType.equalsIgnoreCase("Sleeper") || passenger.classType.equalsIgnoreCase("General"))){
            System.out.println("Invalid class type");
                System.out.println("Enter Class Type: ");
                passenger.classType = sc.nextLine();
        }

        System.out.println("Enter Date of Journey: ");
        passenger.dateOfJourney = sc.nextLine();

        System.out.println("Enter From: ");
        passenger.from = sc.nextLine();

        System.out.println("Enter To: ");
        passenger.to = sc.nextLine();

        System.out.println("\n========================================");
        System.out.println("      RESERVATION CONFIRMED");
        System.out.println("========================================");
        System.out.println("PNR            : " + passenger.PNR);
        System.out.println("Passenger Name : " + passenger.passengerName);
        System.out.println("Age            : " + passenger.age);
        System.out.println("Train Number   : " + passenger.trainNumber);
        System.out.println("Train Name     : " +passenger.trainName);
        System.out.println("Class Type     : " + passenger.classType);
        System.out.println("Date Of Journey: " + passenger.dateOfJourney);
        System.out.println("From           : " + passenger.from);
        System.out.println("To             : " + passenger.to);

        return true;
    }
}