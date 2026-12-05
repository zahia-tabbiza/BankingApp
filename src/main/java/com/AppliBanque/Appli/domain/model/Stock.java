package com.AppliBanque.Appli.domain.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public record Stock(Id id, Symbol symbol, Name name, Price price, Price previousPrice) {

    public BigDecimal variation() {
        if (previousPrice.value().signum() == 0) {
            return BigDecimal.ZERO;
        }
        return price.value().subtract(previousPrice.value())
                .multiply(BigDecimal.valueOf(100))
                .divide(previousPrice.value(), 2, RoundingMode.HALF_UP);
    }

    public record Symbol(String value) {
        public Symbol {
            if (value == null || value.trim().isEmpty()) {
                throw new IllegalArgumentException("Symbol cannot be null ");
            }
            value = value.trim().toUpperCase();
        }
    }

    public record Name(String value) {
        public Name {
            if (value == null || value.trim().isEmpty()) {
                throw new IllegalArgumentException("Name cannot be null ");
            }
            value = value.trim();
        }
    }

    public record Price(BigDecimal value) {
        public Price {
            if (value == null || value.signum() < 0) {
                throw new IllegalArgumentException("Price cannot be null or negative ");
            }
        }
    }
}