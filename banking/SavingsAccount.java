package banking;

public class SavingsAccount extends Account {

    public SavingsAccount(String accountNumber, String customerName, double balance) {
        super(accountNumber, customerName, balance);
    }

    @Override
    public double calculateInterest() {
        return balance * 0.03;
    }
}