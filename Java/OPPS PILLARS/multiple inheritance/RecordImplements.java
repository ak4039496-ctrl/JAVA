
public class RecordImplements {

    interface Printable {

        void print();
    }

    // A record can implement many interfaces
    record Point(int x, int y) implements Comparable<Point>, Printable {

        public int compareTo(Point o) {
            return Integer.compare(x, o.x);
        }

        public void print() {
            System.out.println("(" + x + "," + y + ")");
        }
    }

    public static void main(String[] args) {
        Point a = new Point(1, 2), b = new Point(5, 6);
        a.print();
        System.out.println(a.compareTo(b));   // -1
    }
}
