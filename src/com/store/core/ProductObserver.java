package com.store.core;

import com.store.domain.Product;
import com.store.domain.ProductEvent;

public interface ProductObserver {
    void update(Product product, ProductEvent event);
}