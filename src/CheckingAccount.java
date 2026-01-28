public class CheckingAccount extends BankAccount {

    private double overdraftLimit;

    public CheckingAccount(String accountNumber, String holderName, double overdraftLimit) {
        super(accountNumber, holderName);
        this.overdraftLimit = overdraftLimit;
    }

    
    public void withdraw(double amount) {
        if (amount > 0 && (getBalance() - amount) >= -overdraftLimit) {

            System.out.println("Withdrawn $" + amount);

            if (getBalance() - amount < 0) {
                System.out.println("Overdraft used!");
            }

            setBalance(getBalance() - amount);

        } else {
            System.out.println("Overdraft limit exceeded");
        }
    }

 
    public String getAccountDetails() {
        return "Checking Account #" + getAccountNumber()
                + ", Balance: $" + getBalance()
                + ", Limit: $" + overdraftLimit;
    }
}
