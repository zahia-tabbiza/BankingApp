package com.AppliBanque.Appli.infrastructure.driving.rest;

import com.AppliBanque.Appli.domain.model.Stock;
import com.AppliBanque.Appli.domain.usecase.ListStock;
import com.AppliBanque.Appli.infrastructure.driving.rest.dto.StockDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api/stocks")
@Tag(name = "Stocks", description = "Cours de bourse")
@Slf4j
public class StockController {

    private final ListStock listStocks;

    public StockController(ListStock listStock) {
        this.listStocks = listStock;
    }

    @GetMapping
    @Operation(summary = "Liste tous les cours de bourse")
    @ApiResponse(responseCode = "200", description = "Liste des actions")
    public List<StockDTO> getAllStocks() {
        log.info("GetAll");
        List<StockDTO> result = new ArrayList<>();
        for (Stock stock : listStocks.findAll()) {
            result.add(StockDTO.toStockDTO(stock));
        }
        return result;
    }
}