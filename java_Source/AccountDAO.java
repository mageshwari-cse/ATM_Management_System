import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AccountDAO {

    public boolean login(String accNo, String pin) {

        try {
            Connection con = DBConnection.getConnection();

            String query =
                "SELECT * FROM accounts WHERE account_number=? AND pin=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, accNo);
            ps.setString(2, pin);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public double getBalance(String accNo) {

        try {
            Connection con = DBConnection.getConnection();

            String query =
                "SELECT balance FROM accounts WHERE account_number=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, accNo);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getDouble("balance");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }
}