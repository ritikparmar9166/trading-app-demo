package com.stocky.rewards.service;

import com.stocky.rewards.dto.StatsResponse;
import com.stocky.rewards.entity.Reward;
import com.stocky.rewards.entity.StockPrice;
import com.stocky.rewards.entity.User;
import com.stocky.rewards.repository.RewardRepository;
import com.stocky.rewards.repository.StockPriceRepostory;
import com.stocky.rewards.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class StatsService {

    @Autowired
    RewardRepository rewardRepository;

    @Autowired
    StockPriceRepostory stockPriceRepostory;

    @Autowired
    UserRepository userRepository;

    public StatsResponse getUserStats(Long userId) {

        Optional<User> existingUser = userRepository.findById(userId);
        if (existingUser.isEmpty()) {
            throw new RuntimeException("User with given Id doesn't exists");
        }

        Map<String, BigDecimal> todayShares = new HashMap<>();
        BigDecimal totalValue = BigDecimal.ZERO;

        try {
            LocalDate today = LocalDate.now();
            LocalDateTime startOfDay = today.atStartOfDay();
            LocalDateTime endOfDay = today.atTime(23, 59, 59);

            List<Reward> todayRewards = rewardRepository.findByUserIdAndRewardTimeBetween(userId, startOfDay, endOfDay);

            for (Reward reward : todayRewards) {
                todayShares.put(
                        reward.getStockSymbol(),
                        todayShares.getOrDefault(reward.getStockSymbol(), BigDecimal.ZERO).add(reward.getQuantity())
                );
            }

            List<Reward> allRewards = rewardRepository.findByUserId(userId);
//            System.out.println("This is are all rewards: "+allRewards);

            for (Reward reward : allRewards) {
                BigDecimal latestPrice = stockPriceRepostory
                        .findTopByStockSymbolOrderByLastUpdatedDesc(reward.getStockSymbol())
                        .map(StockPrice::getPrice)
                        .orElse(BigDecimal.ZERO);

                BigDecimal holdingValue = reward.getQuantity().multiply(latestPrice);
                totalValue = totalValue.add(holdingValue);
            }

        } catch (Exception e) {
            System.out.println("Error in getUserStats: " + e.getMessage()); // debug
        }

        return new StatsResponse(todayShares, totalValue);
    }
}
