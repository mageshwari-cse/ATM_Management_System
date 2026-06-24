import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ATMService atm = new ATMService();

        System.out.print("Enter Account Number: ");
        String acc = sc.nextLine();

        while(true) {

            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            if(choice == 1) {

                atm.checkBalance(acc);

            } else if(choice == 2) {

                System.out.print("Enter amount: ");
                double amt = sc.nextDouble();

                atm.deposit(acc, amt);

            } else if(choice == 3) {

                System.out.print("Enter amount: ");
                double amt = sc.nextDouble();

                atm.withdraw(acc, amt);

            } else if(choice == 4) {

                System.out.println("Thank you for using ATM");
                break;
            }
        }
    }
}