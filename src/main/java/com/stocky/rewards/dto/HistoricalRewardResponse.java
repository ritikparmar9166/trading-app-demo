package com.stocky.rewards.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public class HistoricalRewardResponse {
    private LocalDate date;
    private BigDecimal totalInrValue;

    public HistoricalRewardResponse(LocalDate date, BigDecimal totalInrValue) {
        this.date = date;
        this.totalInrValue = totalInrValue;
    }

    public LocalDate getDate() {
        return date;
    }

    public BigDecimal getTotalInrValue() {
        return totalInrValue;
    }
}
