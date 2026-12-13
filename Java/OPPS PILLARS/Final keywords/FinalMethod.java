// Program: Final Method

class Parent {

    // Final method
    final void show() {

        System.out.println("Final Method");
    }
}

public class FinalMethod extends Parent {

    public static void main(String[] args) {

        FinalMethod obj = new FinalMethod();

        obj.show();
    }
}