package com.example.Currency.converter.Currency.Converter.repository;

import com.example.Currency.converter.Currency.Converter.model.ConversionHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConversionHistoryRepository extends JpaRepository<ConversionHistory, Long> {

    List<ConversionHistory> findByFromCurrencyAndToCurrency(String fromCurrency, String toCurrency);
}


