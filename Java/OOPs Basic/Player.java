public class Player {

    String name;

    Player(String name) {
        this.name = name;
    }

    public static void main(String[] args) {

        Player p = new Player("Virat");

        System.out.println(p.name);
    }
}