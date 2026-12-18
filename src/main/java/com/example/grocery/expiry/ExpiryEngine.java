package com.example.grocery.expiry;

import com.example.grocery.database.GroceryDb;
import com.example.grocery.util.DefensiveUtils;
import com.example.grocery.exception.ExceptionHandling;

public class ExpiryEngine {
    private final GroceryDb db;
    private final ExceptionHandling exceptionHandling;

    public ExpiryEngine(GroceryDb db, ExceptionHandling exceptionHandling) {
        this.db = db;
        this.exceptionHandling = exceptionHandling;
    }

    public void trackExpiry() {
        try {
            var items = db.getItems();
            for (var item : items) {
                var expiryDate = DefensiveUtils.calculateExpiryDate(item);
                db.updateExpiryDate(item.getId(), expiryDate);
            }
        } catch (Exception e) {
            exceptionHandling.handleException(e);
        }
    }
}