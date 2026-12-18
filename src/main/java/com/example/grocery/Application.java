package com.example.grocery;

import com.example.grocery.config.AppConfig;
import com.example.grocery.forecasting.ForecastingService;
import com.example.grocery.database.GroceryDb;
import com.example.grocery.expiry.ExpiryEngine;

public class Application {
    public static void main(String[] args) {
        AppConfig config = new AppConfig();
        GroceryDb db = new GroceryDb(config);
        ForecastingService forecast = new ForecastingService(config);
        ExpiryEngine expiry = new ExpiryEngine(db, config);
        // start services
    }
}