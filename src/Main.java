import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {
    private static final String URL = "jdbc:mysql://localhost:3306/lenden";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "54321";

    public static void main(String[] args) {
        try {
            // Load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
            e.printStackTrace();
            return;
        }

        try (
                Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
                Scanner scanner = new Scanner(System.in)
        ) {
            connection.setAutoCommit(false); // Transaction mode

            String debitQuery = "UPDATE accounts SET balance = balance - ? WHERE account_number = ?";
            String creditQuery = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";

            PreparedStatement debitPreparedStatement = connection.prepareStatement(debitQuery);
            PreparedStatement creditPreparedStatement = connection.prepareStatement(creditQuery);

            System.out.print("Enter sender account number: ");
            int senderAccount = scanner.nextInt();

            System.out.print("Enter receiver account number: ");
            int receiverAccount = scanner.nextInt();

            System.out.print("Enter amount to transfer: ");
            double amount = scanner.nextDouble();

            // Show balances before transaction
            System.out.println("\n--- Balances Before Transaction ---");
            printBalance(connection, senderAccount);
            printBalance(connection, receiverAccount);

            // Check balance before proceeding
            if (isSufficient(connection, senderAccount, amount)) {
                // Debit from sender
                debitPreparedStatement.setDouble(1, amount);
                debitPreparedStatement.setInt(2, senderAccount);

                // Credit to receiver
                creditPreparedStatement.setDouble(1, amount);
                creditPreparedStatement.setInt(2, receiverAccount);

                debitPreparedStatement.executeUpdate();
                creditPreparedStatement.executeUpdate();

                connection.commit();
                System.out.println("\nTransaction successful!");

                // Show balances after transaction
                System.out.println("\n--- Balances After Transaction ---");
                printBalance(connection, senderAccount);
                printBalance(connection, receiverAccount);

            } else {
                connection.rollback();
                System.out.println("\nTransaction failed: Insufficient balance.");
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
        }
    }

    static boolean isSufficient(Connection connection, int accountNumber, double amount) {
        try {
            String query = "SELECT balance FROM accounts WHERE account_number = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, accountNumber);

            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                double balance = resultSet.getDouble("balance");
                return balance >= amount;
            }
        } catch (SQLException e) {
            System.out.println("Error checking balance: " + e.getMessage());
        }
        return false;
    }
    static void printBalance(Connection connection, int accountNumber) {
        try {
            String query = "SELECT balance FROM accounts WHERE account_number = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1, accountNumber);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                double balance = resultSet.getDouble("balance");
                System.out.println("Account " + accountNumber + " → Balance: " + balance);
            } else {
                System.out.println("Account " + accountNumber + " not found.");
            }
        } catch (SQLException e) {
            System.out.println("Error fetching balance: " + e.getMessage());
        }
    }

}
