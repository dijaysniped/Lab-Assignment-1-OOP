public class Warrior extends GameChar{
    protected String weaponType;
    protected String armourLevel;

    public Warrior(String name, int health, String weaponType, String armourLevel) {
        super(name, health);
        this.weaponType = weaponType;
        this.armourLevel = armourLevel;
    }

    public void display(){
        System.out.println("Weapon Type: " + weaponType);
        System.out.println("Armour Level: " + armourLevel);
    }


    public String toString() {
    return super.toString() + ", Warrior weapon type='" + weaponType + "', Warrior armourevel='" + armourLevel + "'";
    }
    
}
