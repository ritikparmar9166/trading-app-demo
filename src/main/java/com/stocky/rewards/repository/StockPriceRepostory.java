package com.stocky.rewards.repository;

import com.stocky.rewards.entity.StockPrice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StockPriceRepostory extends JpaRepository<StockPrice,Long> {
    StockPrice findByStockSymbol(String stockSymbol);
    Optional<StockPrice> findTopByStockSymbolOrderByLastUpdatedDesc(String stockSymbol);

}
