package app;

import observer.AppleStoreCustomer;
import observer.Customer;
import store.AppleStore;

public class Main {
    public static void main(String[] args) {
        AppleStore storeAstana = new AppleStore();

        storeAstana.addProduct("iPhone 17 Pro", 1099.00, 20);
        storeAstana.addProduct("iPhone 17 Air", 999.00, 15);
        storeAstana.addProduct("iPhone 17", 799.00, 30);

        Customer customerAida = new AppleStoreCustomer("Aida");
        Customer customerZarina = new AppleStoreCustomer("Zarina");
        storeAstana.addCustomer(customerAida);
        storeAstana.addCustomer(customerZarina);


        storeAstana.updatePrice("iPhone 17 Pro", 999.99);
        storeAstana.updateStock("iPhone 17 Air", 10);
        storeAstana.updatePrice("iPhone 17", 749.99);


        storeAstana.removeCustomer(customerZarina);
        storeAstana.updateStock("iPhone 17 Pro", 5);
    }
}
