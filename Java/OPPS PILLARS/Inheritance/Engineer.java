// Program: Engineer Inheritance

class Worker {

    void task() {

        System.out.println("Worker Task");
    }
}

public class Engineer extends Worker {

    public static void main(String[] args) {

        Engineer e = new Engineer();

        e.task();
    }
}