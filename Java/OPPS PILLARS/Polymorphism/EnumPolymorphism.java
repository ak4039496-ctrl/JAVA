public class EnumPolymorphism {
    enum Operation {
        ADD {
            int apply(int a, int b) {
                return a + b;
            }
        }, // each constant has own behaviour
        SUB {
            int apply(int a, int b) {
                return a - b;
            }
        },
        MUL {
            int apply(int a, int b) {
                return a * b;
            }
        };

        abstract int apply(int a, int b);
    }

    public static void main(String[] args) {
        for (Operation op : Operation.values())
            System.out.println(op + ": " + op.apply(8, 2));
    }
}
