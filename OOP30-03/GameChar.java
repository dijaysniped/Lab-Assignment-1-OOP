public class GameChar {
    private String name;
    private int health;

    public GameChar(String name, int health) {
        this.name = name;
        this.health = health;
    }

    public void attack() {
        System.out.println( name+ "is attacking!");
    }

    public void defend() {
        System.out.println(name + "is defending!");
    }

    public void display(){
        System.out.println("Name: " + name);
        System.out.println("Health: " + health);
    }

    public String toString() {
        return "GameChar (name ='" + name + "', health =" + health + ")";
    }
}