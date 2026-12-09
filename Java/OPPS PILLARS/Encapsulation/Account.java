// Program: Account Number

public class Account {

    // Private data member
    private long accountNumber;

    // Setter method
    public void setAccountNumber(long accountNumber) {

        // Store account number
        this.accountNumber = accountNumber;
    }

    // Getter method
    public long getAccountNumber() {

        // Return account number
        return accountNumber;
    }

    // Main method
    public static void main(String[] args) {

        // Create object
        Account a = new Account();

        // Set account number
        a.setAccountNumber(123456789);

        // Display account number
        System.out.println(a.getAccountNumber());
    }
}