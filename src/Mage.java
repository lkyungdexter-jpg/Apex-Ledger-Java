public class Mage extends Entity {
    private int mana;

    public Mage(String name, double initialBalance, int mana) {
        super(name, initialBalance);
        this.mana = mana;
    }

    @Override
    public void displayProfile() {
        System.out.println("--- Mage Profile ---");
        // Using the protected 'name' from Entity
        System.out.println("Name: " + name);
        System.out.println("Mana Level: " + mana);
        System.out.println("Gold: $" + getBalance());
    }
}