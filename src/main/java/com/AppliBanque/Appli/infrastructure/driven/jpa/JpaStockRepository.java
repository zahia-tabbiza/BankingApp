package com.AppliBanque.Appli.infrastructure.driven.jpa;

import com.AppliBanque.Appli.domain.model.Stock;
import com.AppliBanque.Appli.domain.port.StockRepository;
import com.AppliBanque.Appli.infrastructure.driven.jpa.entity.StockEntity;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class JpaStockRepository implements StockRepository {

    private final JpaStockSpringRepository springRepository;

    public JpaStockRepository(JpaStockSpringRepository springRepository) {
        this.springRepository = springRepository;
    }

    @Override
    public List<Stock> findAll() {
        return springRepository.findAllByOrderBySymbol().stream()
                .map(StockEntity::toStock)
                .toList();
    }
}