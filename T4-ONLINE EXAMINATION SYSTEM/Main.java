import java.util.Scanner;

class Main{

    public static void main(String[] args){

        Scanner sc=new Scanner(System.in);

        User user=new User();

        Exam exam=new Exam();

        boolean isLoggedIn=false;

        int choice;

        do{

            System.out.println("\n=================================================");
            System.out.println("         ONLINE EXAMINATION SYSTEM");
            System.out.println("=================================================");
            System.out.println("1. Login");
            System.out.println("2. Update Profile");
            System.out.println("3. Update Password");
            System.out.println("4. Start Examination");
            System.out.println("5. Logout");
            System.out.println("6. Exit");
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

                        System.out.println("\n========== LOGIN MODULE ==========");

                        isLoggedIn=user.login(sc);

                    }

                    break;

                case 2:

                    if(isLoggedIn){

                        System.out.println("\n====== UPDATE PROFILE ======");

                        user.updateProfile(sc);

                    }

                    else{

                        System.out.println("Please login first.");

                    }

                    break;

                case 3:

                    if(isLoggedIn){

                        System.out.println("\n====== UPDATE PASSWORD ======");

                        user.updatePassword(sc);

                    }

                    else{

                        System.out.println("Please login first.");

                    }

                    break;

                case 4:

                    if(isLoggedIn){

                        System.out.println("\n====== START EXAMINATION ======");

                        exam.startExam(sc);

                    }

                    else{

                        System.out.println("Please login first.");

                    }

                    break;

                case 5:

                    if(isLoggedIn){

                        isLoggedIn=false;

                        System.out.println("Logged out successfully.");

                    }

                    else{

                        System.out.println("No active session found.");

                    }

                    break;

                case 6:

                    System.out.println("==========================================");
                    System.out.println("Thank You For Using Online Examination System");
                    System.out.println("==========================================");

                    break;

                default:

                    System.out.println("Invalid choice! Please enter a number between 1 and 6.");

            }

        }while(choice!=6);

        sc.close();

    }

}