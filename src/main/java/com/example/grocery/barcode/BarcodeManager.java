package com.example.grocery.barcode;

import com.example.grocery.database.GroceryDb;
import com.example.grocery.util.DefensiveUtils;
import com.example.grocery.exception.ExceptionHandling;

public class BarcodeManager {
    private final GroceryDb db;
    private final ExceptionHandling exceptionHandling;

    public BarcodeManager(GroceryDb db, ExceptionHandling exceptionHandling) {
        this.db = db;
        this.exceptionHandling = exceptionHandling;
    }

    public void processBarcode(String barcode) {
        try {
            var item = DefensiveUtils.decodeBarcode(barcode);
            db.saveBarcode(item);
        } catch (Exception e) {
            exceptionHandling.handleException(e);
        }
    }
}