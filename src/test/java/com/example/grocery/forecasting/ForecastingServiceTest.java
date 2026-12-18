package com.example.grocery.forecasting;

import static org.junit.Assert.assertEquals;

import com.example.grocery.database.GroceryDb;
import com.example.grocery.exception.ExceptionHandling;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ForecastingServiceTest {
    private ForecastingService service;
    private GroceryDb db;
    private ExceptionHandling exceptionHandling;

    @BeforeEach
    void setUp() {
        db = new GroceryDb();
        exceptionHandling = new ExceptionHandling();
        service = new ForecastingService(db, exceptionHandling);
    }

    @Test
    void testPredictFutureNeeds() {
        db.saveItem("Item1");
        service.predictFutureNeeds();
        var forecast = db.getItems().get(0);
        assertEquals(100.0, forecast);
    }
}