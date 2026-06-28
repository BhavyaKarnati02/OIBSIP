import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {

    public static void main(String[] args) {

        Random rand=new Random();
        Scanner sc=new Scanner(System.in);

        int score=0;
        char play;

        System.out.println("====================================");
        System.out.println("       NUMBER GUESSING GAME");
        System.out.println("====================================");
        System.out.println("Welcome To The Game!");
        System.out.println("====================================");

        do{

            int attempts=0;

            System.out.println("Enter the minimum number");
            int min=sc.nextInt();

            System.out.println("Enter the maximum number");
            int max=sc.nextInt();

            while(min>=max){
                System.out.println("Invalid range");
                System.out.println("Enter the minimum number");
                min=sc.nextInt();

                System.out.println("Enter the maximum number");
                max=sc.nextInt();
            }

            int randomNum=rand.nextInt(max-min+1)+min;

            System.out.println("Guess a number between "+min+" and "+max);

            while(true){

                System.out.println("Guess a number");
                int guess=sc.nextInt();

                attempts++;

                if(guess<randomNum){
                    System.out.println("Guessed number is too low!");
                }

                else if(guess>randomNum){
                    System.out.println("Guessed number is too high!");
                }

                else{
                    System.out.println("Correct Guess!");
                    System.out.println("Secret Number : "+randomNum);
                    System.out.println("Number of attempts made : "+attempts);

                    score++;

                    System.out.println("Current Score : "+score);

                    break;
                }

            }

            System.out.println("Do you want to play another round? (Y/N)");
            play=sc.next().charAt(0);

        }while(play=='Y'||play=='y');

        System.out.println("====================================");
        System.out.println("GAME OVER");
        System.out.println("Total Rounds Won : "+score);
        System.out.println("Thank You For Playing!");
        System.out.println("====================================");

        sc.close();
    }
}