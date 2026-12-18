package com.example.grocery.forecasting;

import com.example.grocery.database.GroceryDb;
import com.example.grocery.util.DefensiveUtils;
import com.example.grocery.exception.ExceptionHandling;

public class ForecastingService {
    private final GroceryDb db;
    private final ExceptionHandling exceptionHandling;

    public ForecastingService(GroceryDb db, ExceptionHandling exceptionHandling) {
        this.db = db;
        this.exceptionHandling = exceptionHandling;
    }

    public void predictFutureNeeds() {
        try {
            var items = db.getItems();
            for (var item : items) {
                var futureNeeds = DefensiveUtils.predictFutureNeeds(item);
                db.saveForecast(item.getId(), futureNeeds);
            }
        } catch (Exception e) {
            exceptionHandling.handleException(e);
        }
    }
}