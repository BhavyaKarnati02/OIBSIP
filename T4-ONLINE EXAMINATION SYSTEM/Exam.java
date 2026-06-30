import java.util.Scanner;

class Exam{

    int score=0;

    void startExam(Scanner sc){

        score=0;

        int answer;

        System.out.println("\n========================================");
        System.out.println("          ONLINE EXAMINATION");
        System.out.println("========================================");
        System.out.println("Total Questions : 5");
        System.out.println("Time Limit      : 30 Seconds");
        System.out.println("========================================");

        // Question 1
        System.out.println("\nQ1. Which keyword is used to create an object in Java?");
        System.out.println("1. class");
        System.out.println("2. object");
        System.out.println("3. new");
        System.out.println("4. create");
        System.out.print("Enter Answer: ");
        answer=sc.nextInt();

        if(answer==3){
            score++;
        }

        // Question 2
        System.out.println("\nQ2. Which package contains Scanner class?");
        System.out.println("1. java.io");
        System.out.println("2. java.util");
        System.out.println("3. java.lang");
        System.out.println("4. java.awt");
        System.out.print("Enter Answer: ");
        answer=sc.nextInt();

        if(answer==2){
            score++;
        }

        // Question 3
        System.out.println("\nQ3. Which loop executes at least once?");
        System.out.println("1. for");
        System.out.println("2. while");
        System.out.println("3. do-while");
        System.out.println("4. foreach");
        System.out.print("Enter Answer: ");
        answer=sc.nextInt();

        if(answer==3){
            score++;
        }

        // Question 4
        System.out.println("\nQ4. Which symbol is used for single-line comments?");
        System.out.println("1. /*");
        System.out.println("2. //");
        System.out.println("3. <!--");
        System.out.println("4. ##");
        System.out.print("Enter Answer: ");
        answer=sc.nextInt();

        if(answer==2){
            score++;
        }

        // Question 5
        System.out.println("\nQ5. Java is a...");
        System.out.println("1. Operating System");
        System.out.println("2. Programming Language");
        System.out.println("3. Database");
        System.out.println("4. Browser");
        System.out.print("Enter Answer: ");
        answer=sc.nextInt();

        if(answer==2){
            score++;
        }

        System.out.println("\n========================================");
        System.out.println("           EXAM COMPLETED");
        System.out.println("========================================");
        System.out.println("Total Questions : 5");
        System.out.println("Correct Answers : "+score);
        System.out.println("Wrong Answers   : "+(5-score));
        System.out.println("Final Score     : "+score+"/5");

        if(score==5){

            System.out.println("Grade           : A+");

        }

        else if(score>=4){

            System.out.println("Grade           : A");

        }

        else if(score>=3){

            System.out.println("Grade           : B");

        }

        else if(score>=2){

            System.out.println("Grade           : C");

        }

        else{

            System.out.println("Grade           : Fail");

        }

        System.out.println("========================================");

    }

}