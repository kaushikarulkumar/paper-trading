package com.papertrading.pricing;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PriceRepository extends JpaRepository<Price, Long> {

    Optional<Price> findFirstBySymbolOrderByCreatedAtDesc(String symbol);
}
