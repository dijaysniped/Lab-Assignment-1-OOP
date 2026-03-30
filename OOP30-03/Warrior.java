public class Warrior extends GameChar {
    protected String weaponType;
    protected String armourLevel;

    public Warrior(String name, int health, String weaponType, String armourLevel) {
        super(name, health);
        this.weaponType = weaponType;
        this.armourLevel = armourLevel;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Weapon Type: " + weaponType);
        System.out.println("Armour Level: " + armourLevel);
    }

    @Override
    public String toString() {
        return super.toString() + ", Warrior weapon type='" + weaponType + "', Warrior armour level='" + armourLevel + "'";
    }
    
}
