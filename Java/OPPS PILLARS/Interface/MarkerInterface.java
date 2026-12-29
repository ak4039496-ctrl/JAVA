// Marker interface (no methods)
public class MarkerInterface {
    interface Premium {
    }

    static class User {
    }

    static class GoldUser extends User implements Premium {
    }

    public static void main(String[] args) {
        User u = new GoldUser();
        System.out.println(u instanceof Premium);
    }
}
