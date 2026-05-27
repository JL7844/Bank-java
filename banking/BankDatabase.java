package banking;

import java.sql.*;

public class BankDatabase {

    private static final String URL =
            "jdbc:sqlite:walya_bank.db";

    public static Connection connect() throws SQLException {

        return DriverManager.getConnection(URL);
    }

    public static void initializeDatabase() {

        try {

            Connection conn = connect();

            Statement stmt = conn.createStatement();

            stmt.execute(
                    "CREATE TABLE IF NOT EXISTS users (" +
                            "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                            "name TEXT UNIQUE," +
                            "pin TEXT)"
            );

            stmt.execute(
                    "CREATE TABLE IF NOT EXISTS accounts (" +
                            "account_number TEXT PRIMARY KEY," +
                            "customer_name TEXT," +
                            "account_type TEXT," +
                            "balance REAL)"
            );

            stmt.execute(
                    "CREATE TABLE IF NOT EXISTS transactions (" +
                            "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                            "account_number TEXT," +
                            "type TEXT," +
                            "amount REAL," +
                            "date TIMESTAMP DEFAULT CURRENT_TIMESTAMP)"
            );

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public static boolean signUp(String name, String pin) {

        try {

            Connection conn = connect();

            String check =
                    "SELECT * FROM users WHERE name=?";

            PreparedStatement cps =
                    conn.prepareStatement(check);

            cps.setString(1, name);

            ResultSet rs =
                    cps.executeQuery();

            if (rs.next()) {

                conn.close();

                return false;
            }

            String sql =
                    "INSERT INTO users(name,pin) VALUES(?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, pin);

            ps.executeUpdate();

            conn.close();

            return true;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public static boolean signIn(
            String name,
            String pin) {

        try {

            Connection conn = connect();

            String sql =
                    "SELECT * FROM users WHERE name=? AND pin=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, pin);

            ResultSet rs =
                    ps.executeQuery();

            boolean found =
                    rs.next();

            conn.close();

            return found;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public static void createAccount(
            String accountNumber,
            String customerName,
            String type,
            double balance) {

        try {

            Connection conn = connect();

            String sql =
                    "INSERT INTO accounts VALUES(?,?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, accountNumber);
            ps.setString(2, customerName);
            ps.setString(3, type);
            ps.setDouble(4, balance);

            ps.executeUpdate();

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public static double deposit(
            String accountNumber,
            double amount) throws Exception {

        Connection conn = connect();

        String sql =
                "SELECT balance FROM accounts WHERE account_number=?";

        PreparedStatement ps =
                conn.prepareStatement(sql);

        ps.setString(1, accountNumber);

        ResultSet rs =
                ps.executeQuery();

        if (!rs.next()) {

            conn.close();

            throw new Exception("Account Not Found");
        }

        double balance =
                rs.getDouble("balance");

        balance += amount;

        String update =
                "UPDATE accounts SET balance=? WHERE account_number=?";

        PreparedStatement ups =
                conn.prepareStatement(update);

        ups.setDouble(1, balance);

        ups.setString(2, accountNumber);

        ups.executeUpdate();

        saveTransaction(
                accountNumber,
                "Deposit",
                amount);

        conn.close();

        return balance;
    }

    public static double withdraw(
            String accountNumber,
            double amount) throws Exception {

        Connection conn = connect();

        String sql =
                "SELECT balance FROM accounts WHERE account_number=?";

        PreparedStatement ps =
                conn.prepareStatement(sql);

        ps.setString(1, accountNumber);

        ResultSet rs =
                ps.executeQuery();

        if (!rs.next()) {

            conn.close();

            throw new Exception("Account Not Found");
        }

        double balance =
                rs.getDouble("balance");

        if (amount > balance) {

            conn.close();

            throw new Exception("Balance Is Insufficient");
        }

        balance -= amount;

        String update =
                "UPDATE accounts SET balance=? WHERE account_number=?";

        PreparedStatement ups =
                conn.prepareStatement(update);

        ups.setDouble(1, balance);

        ups.setString(2, accountNumber);

        ups.executeUpdate();

        saveTransaction(
                accountNumber,
                "Withdraw",
                amount);

        conn.close();

        return balance;
    }

    public static void transfer(
            String sender,
            String receiver,
            double amount) throws Exception {

        Connection conn = connect();

        String senderSql =
                "SELECT balance FROM accounts WHERE account_number=?";

        PreparedStatement senderPs =
                conn.prepareStatement(senderSql);

        senderPs.setString(1, sender);

        ResultSet senderRs =
                senderPs.executeQuery();

        if (!senderRs.next()) {

            conn.close();

            throw new Exception("Sender Account Not Found");
        }

        double senderBalance =
                senderRs.getDouble("balance");

        if (amount > senderBalance) {

            conn.close();

            throw new Exception("Balance Is Insufficient");
        }

        String receiverSql =
                "SELECT balance FROM accounts WHERE account_number=?";

        PreparedStatement receiverPs =
                conn.prepareStatement(receiverSql);

        receiverPs.setString(1, receiver);

        ResultSet receiverRs =
                receiverPs.executeQuery();

        if (!receiverRs.next()) {

            conn.close();

            throw new Exception("Receiver Account Not Found");
        }

        double receiverBalance =
                receiverRs.getDouble("balance");

        senderBalance -= amount;

        receiverBalance += amount;

        String updateSender =
                "UPDATE accounts SET balance=? WHERE account_number=?";

        PreparedStatement ups1 =
                conn.prepareStatement(updateSender);

        ups1.setDouble(1, senderBalance);

        ups1.setString(2, sender);

        ups1.executeUpdate();

        String updateReceiver =
                "UPDATE accounts SET balance=? WHERE account_number=?";

        PreparedStatement ups2 =
                conn.prepareStatement(updateReceiver);

        ups2.setDouble(1, receiverBalance);

        ups2.setString(2, receiver);

        ups2.executeUpdate();

        saveTransaction(sender,
                "Transfer Sent",
                amount);

        saveTransaction(receiver,
                "Transfer Received",
                amount);

        conn.close();
    }

    public static void saveTransaction(
            String accountNumber,
            String type,
            double amount) {

        try {

            Connection conn = connect();

            String sql =
                    "INSERT INTO transactions(account_number,type,amount)" +
                            " VALUES(?,?,?)";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, accountNumber);
            ps.setString(2, type);
            ps.setDouble(3, amount);

            ps.executeUpdate();

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public static String getAccountDetails(
            String accountNumber) {

        StringBuilder builder =
                new StringBuilder();

        try {

            Connection conn = connect();

            String sql =
                    "SELECT * FROM accounts WHERE account_number=?";

            PreparedStatement ps =
                    conn.prepareStatement(sql);

            ps.setString(1, accountNumber);

            ResultSet rs =
                    ps.executeQuery();

            if (!rs.next()) {

                conn.close();

                return "Account Not Found";
            }

            builder.append("Account Number: ")
                    .append(rs.getString("account_number"))
                    .append("\n");

            builder.append("Customer Name: ")
                    .append(rs.getString("customer_name"))
                    .append("\n");

            builder.append("Account Type: ")
                    .append(rs.getString("account_type"))
                    .append("\n");

            builder.append("Current Balance: ")
                    .append(rs.getDouble("balance"))
                    .append("\n\n");

            builder.append("TRANSACTION HISTORY\n");

            builder.append("---------------------------\n");

            String transSql =
                    "SELECT * FROM transactions " +
                            "WHERE account_number=? " +
                            "ORDER BY id DESC";

            PreparedStatement tps =
                    conn.prepareStatement(transSql);

            tps.setString(1, accountNumber);

            ResultSet trs =
                    tps.executeQuery();

            while (trs.next()) {

                builder.append("Type: ")
                        .append(trs.getString("type"))
                        .append("\n");

                builder.append("Amount: ")
                        .append(trs.getDouble("amount"))
                        .append("\n");

                builder.append("Date: ")
                        .append(trs.getString("date"))
                        .append("\n");

                builder.append("---------------------\n");
            }

            conn.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return builder.toString();
    }
}