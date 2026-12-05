package com.AppliBanque.Appli.infrastructure.driving.rest.dto;

import com.AppliBanque.Appli.domain.model.Stock;

import java.math.BigDecimal;

public record StockDTO(String id, String symbol, String name, BigDecimal price, BigDecimal variation) {

    public static StockDTO toStockDTO(Stock stock) {
        return new StockDTO(
                stock.id().value(),
                stock.symbol().value(),
                stock.name().value(),
                stock.price().value(),
                stock.variation()
        );
    }
}