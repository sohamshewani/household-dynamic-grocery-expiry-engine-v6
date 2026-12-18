package com.example.grocery.ocr;

import com.example.grocery.database.GroceryDb;
import com.example.grocery.util.DefensiveUtils;
import com.example.grocery.exception.ExceptionHandling;

public class OcrProcessor {
    private final GroceryDb db;
    private final ExceptionHandling exceptionHandling;

    public OcrProcessor(GroceryDb db, ExceptionHandling exceptionHandling) {
        this.db = db;
        this.exceptionHandling = exceptionHandling;
    }

    public void processReceipt(String receiptText) {
        try {
            var items = DefensiveUtils.parseReceipt(receiptText);
            for (var item : items) {
                db.saveItem(item);
            }
        } catch (Exception e) {
            exceptionHandling.handleException(e);
        }
    }
}