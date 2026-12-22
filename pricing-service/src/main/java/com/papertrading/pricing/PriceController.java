package com.papertrading.pricing;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Locale;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
public class PriceController {

    private final PriceRepository repository;

    public PriceController(PriceRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/prices/{symbol}")
    public PriceResponse latestPrice(@PathVariable String symbol) {
        return repository.findFirstBySymbolOrderByCreatedAtDesc(symbol.toUpperCase(Locale.ROOT))
                .map(p -> new PriceResponse(p.getSymbol(), p.getPrice(), p.getCreatedAt()))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Unknown symbol"));
    }

    public record PriceResponse(String symbol, BigDecimal price, Instant createdAt) {
    }
}
