package com.example.Currency.converter.Currency.Converter.Controller;

import com.example.Currency.converter.Currency.Converter.model.ConversionHistory;
import com.example.Currency.converter.Currency.Converter.service.CurrencyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/currency")
public class CurrencyController {

    @Autowired
    private CurrencyService currencyService;

    @GetMapping("/convert")
    public double convertCurrency(@RequestParam String from,
                                  @RequestParam String to,
                                  @RequestParam double amount) {
        return currencyService.convertAndSave(from, to, amount);
    }

    @GetMapping("/currencies")
    public Map<String, Number> getSupportedCurrencies(@RequestParam String base) {
        return currencyService.getSupportedCurrencies(base);
    }

    @GetMapping("/history")
    public List<ConversionHistory> getConversionHistory() {
        return currencyService.getHistory();
    }
}



