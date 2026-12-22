package com.papertrading.pricing;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    public static final String PRICE_UPDATED = "price.updated";

    @Bean
    public NewTopic priceUpdatedTopic() {
        return TopicBuilder.name(PRICE_UPDATED).partitions(3).replicas(1).build();
    }
}
