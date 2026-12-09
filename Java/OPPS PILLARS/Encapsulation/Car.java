// Program: Car Details

public class Car {

    // Private variable
    private String model;

    // Setter
    public void setModel(String model) {

        this.model = model;
    }

    // Getter
    public String getModel() {

        return model;
    }

    public static void main(String[] args) {

        Car c = new Car();

        c.setModel("BMW");

        System.out.println(c.getModel());
    }
}