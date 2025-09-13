package com.stocky.rewards.repository;

import com.stocky.rewards.entity.Reward;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface RewardRepository extends JpaRepository<Reward,Long> {
    List<Reward> findByUserIdAndRewardTimeBetween(Long userId,
                                                  LocalDateTime start,
                                                  LocalDateTime end);
    List<Reward> findByUserId(Long userId);
}
