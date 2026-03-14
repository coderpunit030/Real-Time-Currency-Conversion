package com.example.Currency.converter.Currency.Converter.service;

import com.example.Currency.converter.Currency.Converter.model.ConversionHistory;
import com.example.Currency.converter.Currency.Converter.repository.ConversionHistoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.Map;

@Service
public class CurrencyService {
    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private ConversionHistoryRepository historyRepository;

    private static final String API_URL = "https://open.er-api.com/v6/latest/";

    public double convertAndSave(String from, String to, double amount) {
        String url = API_URL + from;
        Map response = restTemplate.getForObject(url, Map.class);

        Map<String, Double> rates = (Map<String, Double>) response.get("rates");
        double rate = rates.get(to);

        double convertedAmount = amount * rate;

        ConversionHistory history = new ConversionHistory(
                from, to, amount, convertedAmount, LocalDateTime.now()
        );
        historyRepository.save(history);

        return convertedAmount;
    }

    public java.util.List<ConversionHistory> getHistory() {
        return historyRepository.findAll();
    }
    public Map<String, Number> getSupportedCurrencies(String base) {
        String url = API_URL + base;
        Map response = restTemplate.getForObject(url, Map.class);

        if (response == null || !response.containsKey("rates")) {
            throw new RuntimeException("Unable to fetch currency rates");
        }

        return (Map<String, Number>) response.get("rates");
    }

}


