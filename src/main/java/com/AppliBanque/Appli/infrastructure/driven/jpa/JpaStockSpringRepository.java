package com.AppliBanque.Appli.infrastructure.driven.jpa;

import com.AppliBanque.Appli.infrastructure.driven.jpa.entity.StockEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JpaStockSpringRepository extends JpaRepository<StockEntity, String> {

    List<StockEntity> findAllByOrderBySymbol();
}