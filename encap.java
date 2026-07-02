

class bankaccount {
    private double balance;

    public void deposite(double amount) {
        if (amount > 0) {
            balance = balance + amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
        } else {
            System.out.println("Insufficient balance");
        }
    }

    // Getter method
    public double getBalance() {
        return balance;
    }
}
public class encap {
   
    public static void main(String[] args) {

        bankaccount account = new bankaccount();

        account.deposite(5000);
        account.withdraw(2000);

        System.out.println("Balance: " + account.getBalance());
    }
    }


