package io.github.maksr703.client;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.springframework.stereotype.Component;

@Component
public class ProductPriceProvider {

    private Map<UUID, BigDecimal> prices = new HashMap<>();

    public BigDecimal getPrice(UUID id, String currency) {
        return prices.getOrDefault(id, BigDecimal.ZERO);
    }
}
