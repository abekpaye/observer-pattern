package store;

import java.util.ArrayList;
import model.Product;
import observer.Customer;

public class AppleStore implements Store {

    private final ArrayList<Product> products = new ArrayList<>();
    private final ArrayList<Customer> customers = new ArrayList<>();

    public void addProduct(String name, double price, int stock) {
        products.add(new Product(name, price, stock));
    }

    @Override
    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    @Override
    public void removeCustomer(Customer customer) {
        customers.remove(customer);
    }

    @Override
    public void notifyCustomers(String productName) {
        for (Product product : products) {
            if (product.getName().equals(productName)) {
                for (Customer customer : customers) {
                    customer.update(productName, product.getPrice(), product.getStock());
                }
                break;
            }
        }
    }

    public void updatePrice(String productName, double newPrice) {
        for (Product product : products) {
            if (product.getName().equals(productName)) {
                product.setPrice(newPrice);
                System.out.println("\n[Store] Price updated for " + productName + ": $" + newPrice);
                notifyCustomers(productName);
                break;
            }
        }
    }

    public void updateStock(String productName, int newStock) {
        for (Product product : products) {
            if (product.getName().equals(productName)) {
                product.setStock(newStock);
                System.out.println("\n[Store] Stock updated for " + productName + ": " + newStock);
                notifyCustomers(productName);
                break;
            }
        }
    }
}
