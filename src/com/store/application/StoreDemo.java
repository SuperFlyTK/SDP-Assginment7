package com.store.application;

import com.store.core.ProductObserver;
import com.store.domain.Product;
import com.store.observers.EmailNotifier;
import com.store.observers.SmsNotifier;

public class StoreDemo {
    public static void main(String[] args) {
        System.out.println("=== STORE NOTIFICATION SYSTEM ===\n");

        Product iPhone = new Product("P001", "iPhone 15", 899.90, 0);
        Product samsung = new Product("P002", "Samsung Galaxy", 749.90, 5);

        ProductObserver aliceEmail = new EmailNotifier("242630@mail.com", "Yerdaulet");
        ProductObserver bobSms = new SmsNotifier("+77052432838");

        iPhone.addObserver(aliceEmail);
        iPhone.addObserver(bobSms);
        samsung.addObserver(aliceEmail);

        System.out.println("1. iPhone arrives in stock:");
        iPhone.setStockQuantity(10);

        System.out.println("2. iPhone price drops:");
        iPhone.setPrice(799.90);

        System.out.println("3. iPhone running low:");
        iPhone.setStockQuantity(2);

        System.out.println("4. Samsung price drops:");
        samsung.setPrice(699.90);

        System.out.println("5. Bob unsubscribes from iPhone:");
        iPhone.removeObserver(bobSms);

        System.out.println("6. iPhone price drops again:");
        iPhone.setPrice(749.90);

        System.out.println("=== SYSTEM WORKS CORRECTLY ===");
    }
}