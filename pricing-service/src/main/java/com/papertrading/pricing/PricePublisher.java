package com.papertrading.pricing;

import java.util.UUID;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class PricePublisher {

    private final KafkaTemplate<String, PriceUpdatedEvent> kafkaTemplate;

    public PricePublisher(KafkaTemplate<String, PriceUpdatedEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(Price price) {
        PriceUpdatedEvent event = new PriceUpdatedEvent(
                UUID.randomUUID(), price.getSymbol(), price.getPrice(), price.getCreatedAt());
        kafkaTemplate.send(KafkaTopicConfig.PRICE_UPDATED, price.getSymbol(), event);
    }
}
