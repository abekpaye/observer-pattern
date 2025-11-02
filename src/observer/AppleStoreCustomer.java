package observer;

public class AppleStoreCustomer implements Customer {
    private String name;

    public AppleStoreCustomer(String name) {
        this.name = name;
    }

    @Override
    public void update(String productName, double newPrice, int newStock) {
        System.out.println("[Customer: " + name + "] Product " + productName +
                " → Price: $" + newPrice + ", Stock: " + newStock);
    }

    public void setName(String name) { this.name = name; }
}
