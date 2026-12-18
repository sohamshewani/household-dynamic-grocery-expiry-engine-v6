package com.example.grocery.config;

public class AppConfig {
    public static final String DATABASE_URL = "jdbc:sqlite:grocery.db";
    public static final String OCR_MODEL_PATH = "path/to/model.txt";
    public static final String BARCODE_SCANNER_PATH = "path/to/scanner.jar";
    public static final String EXPIRY_SERVICE_URL = "http://expiry-service.com/api";
    public static final String FORECASTING_SERVICE_URL = "http://forecasting-service.com/api";
}