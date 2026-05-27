package banking;

public class FixedDepositAccount extends Account {

    public FixedDepositAccount(String accountNumber, String customerName, double balance) {
        super(accountNumber, customerName, balance);
    }

    @Override
    public double calculateInterest() {
        return balance * 0.08;
    }
}