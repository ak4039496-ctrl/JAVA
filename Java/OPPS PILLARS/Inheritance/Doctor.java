// Program: Doctor Inheritance

class Hospital {

    void service() {

        System.out.println("Hospital Service");
    }
}

public class Doctor extends Hospital {

    public static void main(String[] args) {

        Doctor d = new Doctor();

        d.service();
    }
}