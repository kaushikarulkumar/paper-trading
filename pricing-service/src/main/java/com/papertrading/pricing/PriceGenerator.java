package com.papertrading.pricing;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@EnableScheduling
public class PriceGenerator {

    private static final Map<String, BigDecimal> STARTING_PRICES = Map.of(
            "ACME", new BigDecimal("150.00"),
            "BOLT", new BigDecimal("80.00"),
            "CRUX", new BigDecimal("220.00"),
            "DYNO", new BigDecimal("45.00"),
            "ECHO", new BigDecimal("310.00"));

    private static final double MAX_MOVE = 0.005;
    private static final BigDecimal MIN_PRICE = new BigDecimal("1.00");

    private final PriceRepository repository;
    private final PricePublisher publisher;
    private final Map<String, BigDecimal> currentPrices = new HashMap<>();

    public PriceGenerator(PriceRepository repository, PricePublisher publisher) {
        this.repository = repository;
        this.publisher = publisher;
    }

    @Scheduled(fixedRate = 1000)
    public void generatePrices() {
        Instant now = Instant.now();
        List<Price> batch = new ArrayList<>();

        for (String symbol : STARTING_PRICES.keySet()) {
            BigDecimal current = currentPrices.computeIfAbsent(symbol, this::lastKnownPrice);
            BigDecimal next = nextPrice(current);
            currentPrices.put(symbol, next);
            batch.add(new Price(symbol, next, now));
        }

        repository.saveAll(batch);
        batch.forEach(publisher::publish);
    }

    private BigDecimal lastKnownPrice(String symbol) {
        return repository.findFirstBySymbolOrderByCreatedAtDesc(symbol)
                .map(Price::getPrice)
                .orElse(STARTING_PRICES.get(symbol));
    }

    private BigDecimal nextPrice(BigDecimal current) {
        double move = ThreadLocalRandom.current().nextDouble(-MAX_MOVE, MAX_MOVE);
        return current.multiply(BigDecimal.valueOf(1 + move))
                .setScale(2, RoundingMode.HALF_UP)
                .max(MIN_PRICE);
    }
}