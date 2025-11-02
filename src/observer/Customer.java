package observer;

public interface Customer {
    void update(String productName, double newPrice, int newStock);
}