package com.AppliBanque.Appli.domain.port;

import com.AppliBanque.Appli.domain.model.Stock;

import java.util.List;

public interface StockRepository {

    List<Stock> findAll();
}