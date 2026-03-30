public class GameChar {
    protected String name;
    protected int health;

    public GameChar(String name, int health) {
        this.name = name;
        this.health = health;
    }

    
//functional methods
    public void attack() {
        System.out.println( name+ "is attacking!");
    }

    public void defend() {
        System.out.println(name + "is defending!");
    }


//core methods
    public void display(){
        System.out.println("Name: " + name);
        System.out.println("Health: " + health);
    }

    public String toString() {
        return "GameChar (name ='" + name + "', health =" + health + ")";
    }
}