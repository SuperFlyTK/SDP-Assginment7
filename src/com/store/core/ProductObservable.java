package com.store.core;

import com.store.domain.ProductEvent;

public interface ProductObservable {
    void addObserver(ProductObserver observer);
    void removeObserver(ProductObserver observer);
    void notifyObservers(ProductEvent event);
}