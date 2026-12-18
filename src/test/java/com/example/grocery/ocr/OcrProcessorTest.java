package com.example.grocery.ocr;

import static org.junit.Assert.assertEquals;

import com.example.grocery.database.GroceryDb;
import com.example.grocery.exception.ExceptionHandling;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class OcrProcessorTest {
    private OcrProcessor processor;
    private GroceryDb db;
    private ExceptionHandling exceptionHandling;

    @BeforeEach
    void setUp() {
        db = new GroceryDb();
        exceptionHandling = new ExceptionHandling();
        processor = new OcrProcessor(db, exceptionHandling);
    }

    @Test
    void testProcessReceipt() {
        processor.processReceipt("Item1\nItem2\nItem3");
        assertEquals(3, db.getItems().size());
    }
}