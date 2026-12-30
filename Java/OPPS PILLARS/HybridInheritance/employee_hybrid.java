// Employee example
public class employee_hybrid {
    static class Employee {
        void work() {
            System.out.println("work");
        }
    }

    interface Leader {
        default void lead() {
            System.out.println("lead");
        }
    }

    interface Trainer {
        default void train() {
            System.out.println("train");
        }
    }

    static class Manager extends Employee implements Leader, Trainer {
    }

    public static void main(String[] args) {
        Manager obj = new Manager();
        obj.work();
        obj.lead();
        obj.train();
    }
}
