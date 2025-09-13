package com.stocky.rewards.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "rewards")
public class Reward {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "stock_symbol", nullable = false)
    private String stockSymbol;

    @Column(nullable = false, precision = 18, scale = 6)
    private BigDecimal quantity;

    public BigDecimal getPriceAtRewarded() {
        return priceAtRewarded;
    }

    public void setPriceAtRewarded(BigDecimal priceAtRewarded) {
        this.priceAtRewarded = priceAtRewarded;
    }

    @Column(nullable = false, precision = 18, scale = 6)
    private BigDecimal priceAtRewarded;

    @Column(name = "reward_time", nullable = false)
    private LocalDateTime rewardTime;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getStockSymbol() {
        return stockSymbol;
    }

    public void setStockSymbol(String stockSymbol) {
        this.stockSymbol = stockSymbol;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public LocalDateTime getRewardTime() {
        return rewardTime;
    }

    public void setRewardTime(LocalDateTime rewardTime) {
        this.rewardTime = rewardTime;
    }
}
