package com.stocky.rewards.dto;

import java.math.BigDecimal;
import java.util.Map;

public class StatsResponse {
    private Map<String, BigDecimal> todayShares;
    private BigDecimal portfolioValue;

    public StatsResponse(Map<String, BigDecimal> todayShares, BigDecimal portfolioValue) {
        this.todayShares = todayShares;
        this.portfolioValue = portfolioValue;
    }

    public Map<String, BigDecimal> getTodayShares() {
        return todayShares;
    }

    public void setTodayShares(Map<String, BigDecimal> todayShares) {
        this.todayShares = todayShares;
    }

    public BigDecimal getPortfolioValue() {
        return portfolioValue;
    }

    public void setPortfolioValue(BigDecimal portfolioValue) {
        this.portfolioValue = portfolioValue;
    }
}
