package com.AppliBanque.Appli.infrastructure.driven.jpa.entity;

import com.AppliBanque.Appli.domain.model.Id;
import com.AppliBanque.Appli.domain.model.Stock;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "stock")
public class StockEntity {

    @jakarta.persistence.Id
    private String id;

    @Column
    private String symbol;

    @Column
    private String name;

    @Column
    private BigDecimal price;

    @Column(name = "previous_price")
    private BigDecimal previousPrice;

    public Stock toStock() {
        return new Stock(
                new Id(id),
                new Stock.Symbol(symbol),
                new Stock.Name(name),
                new Stock.Price(price),
                new Stock.Price(previousPrice)
        );
    }
}