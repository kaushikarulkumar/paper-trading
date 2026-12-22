package com.papertrading.pricing;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record PriceUpdatedEvent(UUID eventId, String symbol, BigDecimal price, Instant occurredAt) {
}
