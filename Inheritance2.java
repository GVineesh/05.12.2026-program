class BankAccount {
    int accNo;
    String name;
    double balance;

    BankAccount(int a, String n, double b) {
        accNo = a;
        name = n;
        balance = b;
    }
}

class SavingsAccount extends BankAccount {
    double interest;
    double minBalance;

    SavingsAccount(BankAccount b) {
        super(b.accNo, b.name, b.balance);
        interest = 5;
        minBalance = 2000;
    }

    void withdraw(double amount) {
        if (balance - amount >= minBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Withdrawal Rejected");
        }
    }

    void creditInterest() {
        balance = balance + (balance * interest / 100);
    }

    void display() {
        System.out.println("Account No: " + accNo);
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
        System.out.println("Interest: " + interest);
        System.out.println("Minimum Balance: " + minBalance);
    }
}

public class Inheritance2 {
    public static void main(String[] args) {

        BankAccount b1 = new BankAccount(101, "Balaji", 10000);

        SavingsAccount s1 = new SavingsAccount(b1);

        s1.withdraw(3000);
        s1.withdraw(6000);

        s1.creditInterest();

        s1.display();
    }
}