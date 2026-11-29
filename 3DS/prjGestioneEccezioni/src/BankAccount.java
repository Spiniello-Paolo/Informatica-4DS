public class BankAccount {
    float balance;

    public BankAccount() {
        balance = 0;
    }

    public void deposit(int amount) {
        balance += amount;
    }

    public void withdraw(int amount) throws InsuficientFundsException {
        if (amount > balance) {
            throw new InsuficientFundsException("Saldo non disponibile");
        }

        balance -= amount;
    }
}
