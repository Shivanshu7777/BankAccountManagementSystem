import java.util.ArrayList;

public class BankManager {

    public static void main(String[] args) {

        ArrayList<BankAccount> accounts = new ArrayList<>();

        BankAccount savings = new SavingsAccount("12345", "Ravi", 0.02);
        BankAccount checking = new CheckingAccount("67890", "Amit", 500);

        accounts.add(savings);
        accounts.add(checking);

       
        for (BankAccount acc : accounts) {
            System.out.println(acc.getAccountDetails());
        }

        System.out.println("\n--- Transactions ---");

        savings.deposit(200);
        checking.withdraw(100);

        if (savings instanceof SavingsAccount) {
            ((SavingsAccount) savings).applyInterest();
        }

        System.out.println("\n--- Final Details ---");
        for (BankAccount acc : accounts) {
            System.out.println(acc.getAccountDetails());
        }
    }
}
