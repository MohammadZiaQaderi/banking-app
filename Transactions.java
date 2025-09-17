import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Transactions {
    private Connection conn;

    public Transactions(Connection conn) {
        this.conn = conn;
    }

    public void transferMoney(int senderAccountNo, int receiverAccountNo, int balance, int amount) throws SQLException {
        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return;
        }

        String senderQuery = "UPDATE accounts SET balance = balance - ? WHERE account_id = ?";
        String receiverQuery = "UPDATE accounts SET balance = balance + ? WHERE account_id = ?";

        try {
            conn.setAutoCommit(false); // Start transaction

            try (
                PreparedStatement senderStmt = conn.prepareStatement(senderQuery);
                PreparedStatement receiverStmt = conn.prepareStatement(receiverQuery)
            ) {
                // Deduct from sender
                senderStmt.setDouble(1, amount);
                senderStmt.setInt(2, senderAccountNo);
                int senderRows = senderStmt.executeUpdate();

                if (senderRows == 0) {
                    System.out.println("Sender account not found.");
                    conn.rollback();
                    return;
                }

                // Credit to receiver
                receiverStmt.setDouble(1, amount);
                receiverStmt.setInt(2, receiverAccountNo);
                int receiverRows = receiverStmt.executeUpdate();

                if (receiverRows == 0) {
                    System.out.println("Receiver account not found.");
                    conn.rollback();
                    return;
                }

                conn.commit();
                System.out.println("Transaction successful!");

            } catch (SQLException e) {
                conn.rollback(); // Roll back on error
                System.out.println("Transaction failed. Rolled back.");
                throw e;
            } finally {
                conn.setAutoCommit(true); // Restore auto-commit
            }

        } catch (SQLException e) {
            throw new SQLException("Error during transaction: " + e.getMessage(), e);
        }
    }
}
