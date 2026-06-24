import java.util.Scanner;

public class LoginTest {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AccountDAO dao = new AccountDAO();

        System.out.print("Enter Account Number: ");
        String acc = sc.nextLine();

        System.out.print("Enter PIN: ");
        String pin = sc.nextLine();

        boolean result = dao.login(acc, pin);

        if (result) {

            System.out.println("Login Successful ✅");

            double balance = dao.getBalance(acc);
            System.out.println("Balance: " + balance);

        } else {

            System.out.println("Invalid Account ❌");
        }
    }
}