package banking;

public class CheckingAccount extends Account {

    public CheckingAccount(String accountNumber, String customerName, double balance) {
        super(accountNumber, customerName, balance);
    }

    @Override
    public double calculateInterest() {
        return 0;
    }
}