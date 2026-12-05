package com.AppliBanque.Appli.domain.usecase;


import com.AppliBanque.Appli.domain.model.Stock;
import com.AppliBanque.Appli.domain.port.StockRepository;

import java.util.List;

public class ListStock {

    private final StockRepository stockRepository;

    public ListStock(StockRepository stockRepository) {
        this.stockRepository = stockRepository;
    }

    public List<Stock> findAll() {
        return stockRepository.findAll();
    }
}