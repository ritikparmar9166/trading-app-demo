package com.stocky.rewards.service;

import com.stocky.rewards.dto.HistoricalRewardResponse;
import com.stocky.rewards.dto.RewardRequest;
import com.stocky.rewards.entity.Ledger;
import com.stocky.rewards.entity.Reward;
import com.stocky.rewards.entity.StockPrice;
import com.stocky.rewards.entity.User;
import com.stocky.rewards.enums.AccountType;
import com.stocky.rewards.repository.LedgerRepository;
import com.stocky.rewards.repository.RewardRepository;
import com.stocky.rewards.repository.StockPriceRepostory;
import com.stocky.rewards.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Service
@Transactional
public class RewardService {
    @Autowired
    RewardRepository rewardRepository;

    @Autowired
    StockPriceRepostory stockPriceRepostory;

    @Autowired
    LedgerRepository ledgerRepository;

    @Autowired
    UserRepository userRepository;

    public Reward rewardUser(RewardRequest request){
        StockPrice stockPrice;
        try{
            stockPrice=stockPriceRepostory.findByStockSymbol(request.getStockSymbol());
        }
        catch (Exception e){
            throw new RuntimeException("Stock not found: " + request.getStockSymbol());
        }
        BigDecimal price=stockPrice.getPrice().multiply(request.getQuantity());

        BigDecimal brokerage = price.multiply(BigDecimal.valueOf(0.0005));
        BigDecimal stt = price.multiply(BigDecimal.valueOf(0.001));
        BigDecimal totalPrice = price.add(brokerage).add(stt);

        Reward reward = new Reward();
        reward.setUserId(request.getUserId());
        reward.setQuantity(request.getQuantity());
        reward.setStockSymbol(request.getStockSymbol());
        reward.setPriceAtRewarded(stockPrice.getPrice());
        reward.setRewardTime(LocalDateTime.now());

        try {
            rewardRepository.save(reward);
        }
        catch (Exception e){
            throw new RuntimeException("Error in saving reward to database: "+ e);
        }

        try{
            ledgerRepository.save(new Ledger(request.getUserId(), request.getStockSymbol(),
                    "DEBIT", AccountType.STOCK_ASSET, price));


            ledgerRepository.save(new Ledger(request.getUserId(), request.getStockSymbol(),
                    "DEBIT", AccountType.BROKERAGE_EXPENSE , brokerage));


            ledgerRepository.save(new Ledger(request.getUserId(), request.getStockSymbol(),
                    "DEBIT", AccountType.STT_EXPENSE, stt));


            ledgerRepository.save(new Ledger(request.getUserId(), request.getStockSymbol(),
                    "CREDIT", AccountType.CASH, totalPrice));
        }
        catch (Exception e){
            throw new RuntimeException("Error in saving Ledger: "+ e);
        }

        return reward;

    }

    public List<Reward> getTodayRewards(Long userId) {
        LocalDate today=LocalDate.now();
        LocalDateTime todayStart=today.atStartOfDay();
        LocalDateTime todayEnd=today.atTime(23,59,59);

        try{
            return rewardRepository.findByUserIdAndRewardTimeBetween(userId, todayStart,todayEnd);
        }
        catch (Exception e){
            throw new RuntimeException("unable to retrieve stocks for user: "+ userId);
        }
    }

    public List<HistoricalRewardResponse>getHistory(Long userId){
        Optional<User> existingUser = userRepository.findById(userId);
        if (existingUser.isEmpty()) {
            throw new RuntimeException("User with given Id doesn't exists");
        }
        LocalDate today = LocalDate.now();
        LocalDateTime startDate = LocalDateTime.of(2000, 1, 1, 0, 0);
        LocalDateTime endDate = today.minusDays(1).atTime(23, 59, 59);

        List<Reward> rewards = rewardRepository
                .findByUserIdAndRewardTimeBetween(userId, startDate, endDate);
//        System.out.println(rewards);

        Map<LocalDate, BigDecimal> dailyTotals = new HashMap<>();
        for (Reward reward : rewards) {
            LocalDate date = reward.getRewardTime().toLocalDate();
            BigDecimal value = reward.getQuantity().multiply(reward.getPriceAtRewarded());
            dailyTotals.put(date, dailyTotals.getOrDefault(date, BigDecimal.ZERO).add(value));
        }
        List<HistoricalRewardResponse> response = new ArrayList<>();
        for (Map.Entry<LocalDate, BigDecimal> entry : dailyTotals.entrySet()) {
            response.add(new HistoricalRewardResponse(entry.getKey(), entry.getValue()));
        }
//        System.out.println(response);
        response.sort(Comparator.comparing(HistoricalRewardResponse::getDate));
        return response;

    }
}
