// Program: Fan Speed

public class Fan {

    private int speed;

    public void setSpeed(int speed) {

        this.speed = speed;
    }

    public int getSpeed() {

        return speed;
    }

    public static void main(String[] args) {

        Fan f = new Fan();

        f.setSpeed(5);

        System.out.println(f.getSpeed());
    }
}