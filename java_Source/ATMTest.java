import java.util.Scanner;

public class ATMTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ATMService atm = new ATMService();

        System.out.print("Enter Account: ");
        String acc = sc.nextLine();

        System.out.println("1.Deposit 2.Withdraw");
        int choice = sc.nextInt();

        if(choice == 1) {

            System.out.print("Enter Amount: ");
            double amt = sc.nextDouble();

            atm.deposit(acc, amt);

        } else {

            System.out.print("Enter Amount: ");
            double amt = sc.nextDouble();

            atm.withdraw(acc, amt);
        }
    }
}