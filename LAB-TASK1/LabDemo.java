public class LabDemo {
    public static void main(String[] args) {

        Lab lab1 = new Lab();
        Lab lab2 = new Lab("Tech University","IT");
        Lab lab3 = new Lab("Tech University","IT", "B");
        Lab lab4 = new Lab("Tech University","IT", "C", "Networking Lab", 50, 10, new Date(6,7,2016));
        Lab lab5 = new Lab(lab4);
        lab4.bookComputers(5); //booking comps
        lab4.cancelBooking(3); //cancel

        System.out.println("Lab4 equals Lab5: " + lab4.equals(lab5)); 

        System.out.println("\nLab Details:\n");
        System.out.println(lab1);
        System.out.println(lab2);
        System.out.println(lab3);
        System.out.println(lab4);
        System.out.println(lab5);
        System.out.println("Total Labs Created: " + Lab.getTotalLabs());
    }
}