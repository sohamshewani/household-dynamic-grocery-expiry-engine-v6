package com.example.grocery.barcode;

import static org.junit.Assert.assertEquals;

import com.example.grocery.database.GroceryDb;
import com.example.grocery.exception.ExceptionHandling;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BarcodeManagerTest {
    private BarcodeManager manager;
    private GroceryDb db;
    private ExceptionHandling exceptionHandling;

    @BeforeEach
    void setUp() {
        db = new GroceryDb();
        exceptionHandling = new ExceptionHandling();
        manager = new BarcodeManager(db, exceptionHandling);
    }

    @Test
    void testProcessBarcode() {
        manager.processBarcode("12345678901234567890");
        assertEquals(1, db.getItems().size());
    }
}