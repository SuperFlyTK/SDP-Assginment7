package com.store.observers;

import com.store.core.ProductObserver;
import com.store.domain.Product;
import com.store.domain.ProductEvent;

public class SmsNotifier implements ProductObserver {
    private final String phoneNumber;

    public SmsNotifier(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.length() < 10) {
            throw new IllegalArgumentException("Invalid phone number");
        }
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void update(Product product, ProductEvent event) {
        String message = createMessage(product, event);
        sendSms(message);
    }

    private String createMessage(Product product, ProductEvent event) {
        String base = product.getName() + " - " + product.getPrice() + " USD ";

        switch (event) {
            case IN_STOCK: return base + "now in stock!";
            case PRICE_DROP: return base + "price dropped!";
            case BACK_IN_STOCK: return base + "back in stock!";
            case LOW_STOCK: return base + "running out!";
            default: return base + "updated.";
        }
    }

    private void sendSms(String message) {
        System.out.println("=== SMS ===");
        System.out.println("To: " + phoneNumber);
        System.out.println("Message: " + message);
        System.out.println("===========\n");
    }
}