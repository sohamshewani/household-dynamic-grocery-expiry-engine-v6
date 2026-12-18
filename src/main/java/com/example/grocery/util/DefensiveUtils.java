package com.example.grocery.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class DefensiveUtils {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static List<String> parseReceipt(String receiptText) {
        // Simplified parsing for demonstration
        return List.of(receiptText.split("\n"));
    }

    public static String decodeBarcode(String barcode) {
        // Simplified barcode decoding for demonstration
        return barcode;
    }

    public static java.util.Date calculateExpiryDate(String item) {
        var expiryDate = LocalDate.parse(item, FORMATTER).plusDays(30).toDateTimeAtStartOfDay().toInstant(java.time.ZoneOffset.UTC).toEpochMilli();
        return new java.util.Date(expiryDate);
    }

    public static double predictFutureNeeds(String item) {
        // Simplified prediction for demonstration
        return 100.0;
    }
}