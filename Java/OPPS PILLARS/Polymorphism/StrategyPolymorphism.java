public class StrategyPolymorphism {
    interface Discount {
        double apply(double price);
    }

    static class Festival implements Discount {
        public double apply(double p) {
            return p * 0.80;
        }
    } // 20% off

    static class Student implements Discount {
        public double apply(double p) {
            return p * 0.90;
        }
    } // 10% off

    static void checkout(double price, Discount d) {
        System.out.println("Pay: " + d.apply(price));
    }

    public static void main(String[] args) {
        checkout(1000, new Festival());
        checkout(1000, new Student());
    }
}
