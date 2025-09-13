package com.stocky.rewards.service;

import com.stocky.rewards.entity.StockPrice;
import com.stocky.rewards.repository.StockPriceRepostory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
public class StockPriceService {
    private static final Logger log = LoggerFactory.getLogger(StockPriceService.class);
    @Autowired
    StockPriceRepostory stockPriceRepostory;

    private final Random random = new Random();

    @Scheduled(fixedRate = 60 * 60 * 1000)
    public void updatePrices() {
        List<StockPrice> stocks = stockPriceRepostory.findAll();

        for(StockPrice stock:stocks){
            BigDecimal oldPrice=stock.getPrice();
            double changePercent=(random.nextDouble()*10) - 5;
            BigDecimal x=BigDecimal.valueOf(1 + (changePercent / 100));

            BigDecimal newPrice=oldPrice.multiply(x).setScale(2, RoundingMode.HALF_UP);
            stock.setPrice(newPrice);
            stock.setLastUpdated(LocalDateTime.now());
        }
        stockPriceRepostory.saveAll(stocks);
        log.info("price updated");
    }

}
