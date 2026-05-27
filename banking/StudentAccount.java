package banking;

public class StudentAccount extends Account {

    public StudentAccount(String accountNumber, String customerName, double balance) {
        super(accountNumber, customerName, balance);
    }

    @Override
    public double calculateInterest() {
        return balance * 0.01;
    }
}