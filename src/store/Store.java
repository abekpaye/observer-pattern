package store;

import observer.Customer;

public interface Store {
    void addCustomer(Customer customer);
    void removeCustomer(Customer customer);
    void notifyCustomers(String productName);
}