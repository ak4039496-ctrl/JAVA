public class MarkerInterfaces {
    interface Secure { }     // marker: no methods
    interface Loggable { }   // marker: no methods

    static class Order implements Secure, Loggable { }   // carries two tags

    public static void main(String[] args) {
        Order o = new Order();
        System.out.println("Secure? " + (o instanceof Secure));
        System.out.println("Loggable? " + (o instanceof Loggable));
    }
}
