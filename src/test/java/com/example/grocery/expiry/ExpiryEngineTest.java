package com.example.grocery.expiry;

import static org.junit.Assert.assertEquals;

import com.example.grocery.database.GroceryDb;
import com.example.grocery.exception.ExceptionHandling;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ExpiryEngineTest {
    private ExpiryEngine engine;
    private GroceryDb db;
    private ExceptionHandling exceptionHandling;

    @BeforeEach
    void setUp() {
        db = new GroceryDb();
        exceptionHandling = new ExceptionHandling();
        engine = new ExpiryEngine(db, exceptionHandling);
    }

    @Test
    void testTrackExpiry() {
        db.saveItem("Item1");
        engine.trackExpiry();
        var expiryDate = db.getItems().get(0);
        assertEquals("2023-10-01", expiryDate);
    }
}