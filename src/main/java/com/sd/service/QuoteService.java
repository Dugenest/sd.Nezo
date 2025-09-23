package com.sd.service;

import com.sd.data.Quote;
import com.sd.repository.QuoteRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class QuoteService {

    private final QuoteRepository repository;

    public QuoteService(QuoteRepository repository) {
        this.repository = repository;
    }

    public Quote addQuote(Quote quote) {
        quote.setCreatedAt(LocalDateTime.now());
        return repository.save(quote);
    }

    public Quote updateQuote(Long id, Quote quote) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setTitleQuote(quote.getTitleQuote());
                    existing.setQuote(quote.getQuote());
                    existing.setUpdatedAt(LocalDateTime.now());
                    return repository.save(existing);
                })
                .orElseThrow(() -> new RuntimeException("Quote not found"));
    }

    public void deleteQuote(Long id) {
        repository.deleteById(id);
    }

    public Optional<Quote> getQuoteById(Long id) {
        return repository.findById(id);
    }

    public List<Quote> getAllQuotes() {
        return repository.findAll();
    }
}

