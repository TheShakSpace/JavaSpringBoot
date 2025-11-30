package com.example.currencyconverter.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class CurrencyConversionService {

    // Base currency: USD
    private final Map<String, Double> rates = new HashMap<>();

    public CurrencyConversionService() {
        // Example rates (NOT real-time)
        rates.put("USD", 1.0);     // US Dollar
        rates.put("INR", 83.0);    // Indian Rupee
        rates.put("EUR", 0.92);    // Euro
        rates.put("GBP", 0.78);    // British Pound
        rates.put("JPY", 150.0);   // Japanese Yen
    }

    public double convert(String from, String to, double amount) {
        from = from.toUpperCase();
        to = to.toUpperCase();

        if (!rates.containsKey(from)) {
            throw new IllegalArgumentException("Unsupported currency: " + from);
        }
        if (!rates.containsKey(to)) {
            throw new IllegalArgumentException("Unsupported currency: " + to);
        }

        // Convert from -> USD, then USD -> to
        double amountInUsd = amount / rates.get(from);
        return amountInUsd * rates.get(to);
    }

    public Map<String, Double> getAllRates() {
        return rates;
    }
}
