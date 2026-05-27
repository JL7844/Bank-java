package banking;

public class Main {

    public static void main(String[] args) {

        try {

            Class.forName("org.sqlite.JDBC");

            System.out.println("SQLITE WORKING");

        } catch (Exception e) {

            e.printStackTrace();
        }

        BankDatabase.initializeDatabase();

        LoginUI ui = new LoginUI();

        ui.setVisible(true);
    }
}