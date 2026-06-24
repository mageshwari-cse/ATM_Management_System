import java.sql.*;

public class ATMService {

    public void checkBalance(String accNo) {

        try {
            Connection con = DBConnection.getConnection();

            String sql =
                "SELECT balance FROM accounts WHERE account_number=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, accNo);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                System.out.println("Balance: " + rs.getDouble("balance"));
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void deposit(String accNo, double amount) {

        try {
            Connection con = DBConnection.getConnection();

            String sql =
                "UPDATE accounts SET balance = balance + ? WHERE account_number=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, amount);
            ps.setString(2, accNo);

            ps.executeUpdate();

            System.out.println("Deposit Successful");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void withdraw(String accNo, double amount) {

        try {
            Connection con = DBConnection.getConnection();

            String check =
                "SELECT balance FROM accounts WHERE account_number=?";

            PreparedStatement ps = con.prepareStatement(check);
            ps.setString(1, accNo);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                double balance = rs.getDouble("balance");

                if(balance >= amount) {

                    String sql =
                        "UPDATE accounts SET balance = balance - ? WHERE account_number=?";

                    PreparedStatement ps2 = con.prepareStatement(sql);
                    ps2.setDouble(1, amount);
                    ps2.setString(2, accNo);

                    ps2.executeUpdate();

                    System.out.println("Withdraw Successful");

                } else {
                    System.out.println("Insufficient Balance");
                }
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}