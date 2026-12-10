// Program: Pen Color

public class Pen {

    private String color;

    public void setColor(String color) {

        this.color = color;
    }

    public String getColor() {

        return color;
    }

    public static void main(String[] args) {

        Pen p = new Pen();

        p.setColor("Blue");

        System.out.println(p.getColor());
    }
}