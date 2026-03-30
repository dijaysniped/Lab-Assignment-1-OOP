public class Demo {
    public static void main(String[] args) {

        GameChar gc = new GameChar("Hero", 100);
        Warrior w1 = new Warrior("Warrior 101", 120, "Sword", 50);
        Knight k1 = new Knight("Knight 101", 150, "Lance", 80, "Shadow", "Avalon");

        //calling methods
        System.out.println("=== GameCharacter ===");
        gc.display();
        System.out.println(gc.toString());
        gc.attack();
        gc.defend();

        System.out.println("\n=== Warrior ===");
        w1.display();
        System.out.println(w1.toString());
        w1.attack();
        w1.defend();

        System.out.println("\n=== Knight ===");
        k1.display();
        System.out.println(k1.toString());
        k1.attack();
        k1.defend();
    }
}
