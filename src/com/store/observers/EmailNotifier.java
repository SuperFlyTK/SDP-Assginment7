package com.store.observers;

import com.store.core.ProductObserver;
import com.store.domain.Product;
import com.store.domain.ProductEvent;

public class EmailNotifier implements ProductObserver {
    private final String email;
    private final String customerName;

    public EmailNotifier(String email, String customerName) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email");
        }
        this.email = email;
        this.customerName = customerName;
    }

    @Override
    public void update(Product product, ProductEvent event) {
        String subject = createSubject(product, event);
        String body = createBody(product, event);
        sendEmail(subject, body);
    }

    private String createSubject(Product product, ProductEvent event) {
        switch (event) {
            case IN_STOCK: return "Product '" + product.getName() + "' is now in stock!";
            case BACK_IN_STOCK: return "Product '" + product.getName() + "' is back in stock!";
            case PRICE_DROP: return "Price dropped for '" + product.getName() + "'!";
            case LOW_STOCK: return "Product '" + product.getName() + "' is running out!";
            default: return "Product notification";
        }
    }

    private String createBody(Product product, ProductEvent event) {
        return String.format(
                "Dear %s,\n\nProduct: %s\nPrice: %.2f USD\nIn stock: %d items\n\nBest regards,\nStore Team",
                customerName, product.getName(), product.getPrice(), product.getStockQuantity()
        );
    }

    private void sendEmail(String subject, String body) {
        System.out.println("=== EMAIL ===");
        System.out.println("To: " + email);
        System.out.println("Subject: " + subject);
        System.out.println("Body:\n" + body);
        System.out.println("=============\n");
    }
}