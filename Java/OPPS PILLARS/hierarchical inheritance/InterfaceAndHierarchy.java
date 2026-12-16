 interface Printable {

    void printLabel();
}

class ShippingItem {

    protected String itemName;

    ShippingItem(String itemName) {
        this.itemName = itemName;
    }
}

class BookShipment extends ShippingItem implements Printable {

    BookShipment(String itemName) {
        super(itemName);
    }

    @Override
    public void printLabel() {
        System.out.println("Book shipment: " + itemName);
    }
}

class FoodShipment extends ShippingItem implements Printable {

    FoodShipment(String itemName) {
        super(itemName);
    }

    @Override
    public void printLabel() {
        System.out.println("Food shipment: " + itemName);
    }
}

public class InterfaceAndHierarchy {

    public static void main(String[] args) {

        Printable[] labels = {new BookShipment("Science Book"), new FoodShipment("Fruit Box")};
        for (Printable label : labels) {
            label.printLabel();
        }
    }
}
