package com.example.currencyconverter.controller;

import com.example.currencyconverter.dto.CurrencyConversionResponse;
import com.example.currencyconverter.service.CurrencyConversionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/currency")
public class CurrencyConversionController {

    private final CurrencyConversionService conversionService;

    public CurrencyConversionController(CurrencyConversionService conversionService) {
        this.conversionService = conversionService;
    }

    // Example call:
    // GET /api/currency/convert?from=USD&to=INR&amount=10
    @GetMapping("/convert")
    public CurrencyConversionResponse convert(
            @RequestParam String from,
            @RequestParam String to,
            @RequestParam double amount
    ) {
        double converted = conversionService.convert(from, to, amount);
        double rate = converted / amount;

        return new CurrencyConversionResponse(
                from.toUpperCase(),
                to.toUpperCase(),
                amount,
                converted,
                rate
        );
    }
}
