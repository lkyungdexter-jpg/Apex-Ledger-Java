// 1. Make sure it extends the Entity class we made earlier
public class Knight extends Entity {
    // 2. Add a private variable for armor
    private int armorRating;

    // 3. Write the Constructor
    public Knight(String name, double initialBalance, int armorRating) {
        // CALL THE PARENT CONSTRUCTOR HERE (Requirement 1)
        super(name, initialBalance);
        this.armorRating = armorRating;
    }

    // 4. A method that uses the 'protected' variable from the parent
    public void displayProfile() {
        // Can we use 'name' here directly? Yes, because it's protected!
        System.out.println("Knight Name: " + name);
        System.out.println("Armor Rating: " + armorRating);
        // We have to use the Getter for balance because it was private!
        System.out.println("Current Gold: " + getBalance());
    }
}