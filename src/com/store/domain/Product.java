package com.store.domain;

import com.store.core.ProductObservable;
import com.store.core.ProductObserver;
import java.util.*;

public class Product implements ProductObservable {
    private final String id;
    private final String name;
    private double price;
    private int stockQuantity;
    private boolean wasOutOfStock;

    private final List<ProductObserver> observers = new ArrayList<>();

    public Product(String id, String name, double price, int stockQuantity) {
        this.id = Objects.requireNonNull(id);
        this.name = Objects.requireNonNull(name);
        setPrice(price);
        setStockQuantity(stockQuantity);
        this.wasOutOfStock = stockQuantity == 0;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStockQuantity() { return stockQuantity; }
    public boolean isInStock() { return stockQuantity > 0; }

    public void setPrice(double newPrice) {
        if (newPrice < 0) throw new IllegalArgumentException("Price cannot be negative");

        double oldPrice = this.price;
        this.price = newPrice;

        if (newPrice < oldPrice) {
            notifyObservers(ProductEvent.PRICE_DROP);
        }
    }

    public void setStockQuantity(int newQuantity) {
        if (newQuantity < 0) throw new IllegalArgumentException("Stock cannot be negative");

        int oldQuantity = this.stockQuantity;
        this.stockQuantity = newQuantity;
        handleStockChange(oldQuantity, newQuantity);
    }

    @Override
    public void addObserver(ProductObserver observer) {
        Objects.requireNonNull(observer);
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void removeObserver(ProductObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(ProductEvent event) {
        List<ProductObserver> observersCopy = new ArrayList<>(observers);
        for (ProductObserver observer : observersCopy) {
            observer.update(this, event);
        }
    }

    private void handleStockChange(int oldQuantity, int newQuantity) {
        boolean wasAvailable = oldQuantity > 0;
        boolean isAvailable = newQuantity > 0;

        if (!wasAvailable && isAvailable) {
            notifyObservers(wasOutOfStock ? ProductEvent.BACK_IN_STOCK : ProductEvent.IN_STOCK);
            wasOutOfStock = false;
        } else if (wasAvailable && !isAvailable) {
            wasOutOfStock = true;
        } else if (isAvailable && newQuantity <= 3) {
            notifyObservers(ProductEvent.LOW_STOCK);
        }
    }

    @Override
    public String toString() {
        return String.format("Product{name='%s', price=%.2f, stock=%d}", name, price, stockQuantity);
    }
}