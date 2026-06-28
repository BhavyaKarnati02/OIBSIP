class ATM{

    double balance=1000.00;

    String history="";

    void checkBalance(){

        System.out.printf("Current Balance : Rs.%.2f\n",balance);

    }

    void deposit(double amount){

        if(amount<=0){

            System.out.println("Amount must be greater than 0.");

        }

        else{

            balance=balance+amount;

            history=history+"\nDeposited Rs."+amount;

            System.out.println("Amount deposited successfully.");

            System.out.printf("Current Balance : Rs.%.2f\n",balance);

        }

    }

    void withdraw(double amount){

        if(amount<=0){

            System.out.println("Amount must be greater than 0.");

        }

        else if(amount>balance){

            System.out.println("Insufficient Funds.");

        }

        else{

            balance=balance-amount;

            history=history+"\nWithdrawn Rs."+amount;

            System.out.println("Amount withdrawn successfully.");

            System.out.printf("Current Balance : Rs.%.2f\n",balance);

        }

    }

    void transactionHistory(){

        System.out.println("\n========== TRANSACTION HISTORY ==========");

        if(history.isEmpty()){

            System.out.println("No transactions available.");

        }

        else{

            System.out.println(history);

        }

    }

}