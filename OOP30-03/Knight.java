public class Knight extends Warrior {

    protected String horseName;
    protected String kingdom;

    public Knight(String name, int health, String weaponType, String armourLevel, String horseName, String kingdom) {
        super(name, health, weaponType, armourLevel);
        this.horseName = horseName;
        this.kingdom = kingdom;
    }

    public void display() {
        super.display(); 
        System.out.println("Horse Name: " + horseName);
        System.out.println("Kingdom: " + kingdom);
    }

    
    public String toString() {
        return super.toString() +", Knight [HorseName=" + horseName +", Kingdom=" + kingdom + "]";
    }
}