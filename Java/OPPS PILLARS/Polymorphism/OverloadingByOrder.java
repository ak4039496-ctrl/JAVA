public class OverloadingByOrder {
    // Same types, but in a different order
    static void info(int id, String name) { System.out.println("id first: " + id + " " + name); }
    static void info(String name, int id) { System.out.println("name first: " + name + " " + id); }

    public static void main(String[] args) {
        info(1, "Amit");
        info("Amit", 1);
    }
}
