public class Demo {

    Demo() {
        System.out.println("Demo Constructor");
    }

    public static void main(String[] args) {

        Demo d = new Demo();//Agar baad mein es object ko use karna ho
        // kyuki  object ka reference d mein save hota hai
        new Demo();//Agar baad mein es object ko use nhi  karna hai to ye
    }
}