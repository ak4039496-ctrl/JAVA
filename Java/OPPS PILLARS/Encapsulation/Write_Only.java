class Account {

    private int pin;

    public void setPin(int pin) {
        this.pin = pin;
    }
}

class Write_Only {
    public static void main(String[] args) {

        Account a = new Account();

        a.setPin(1234);
    }
}