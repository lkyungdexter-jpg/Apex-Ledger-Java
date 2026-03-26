public abstract class Entity implements ITradable {
    protected String name;
    private double balance; // Encapsulation: Hidden from everyone

    public Entity(String name, double initialBalance) {
        this.name = name;
        this.balance = initialBalance;
    }

    // A "Getter" so people can see the balance without changing it directly
    public double getBalance() {
        return this.balance;
    }

    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println(name + " deposited $" + amount);
        }
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= balance) {
            this.balance -= amount;
        } else {
            System.out.println("Insufficient funds!");
        }
    }
}