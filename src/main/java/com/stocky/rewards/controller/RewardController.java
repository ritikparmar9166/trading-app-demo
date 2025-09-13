package com.stocky.rewards.controller;

import com.stocky.rewards.dto.HistoricalRewardResponse;
import com.stocky.rewards.dto.RewardRequest;
import com.stocky.rewards.entity.Reward;
import com.stocky.rewards.service.RewardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class RewardController {
    @Autowired
    RewardService rewardService;

    @PostMapping("/reward")
    public ResponseEntity<Reward> rewardUser(@RequestBody RewardRequest request) {
        Reward reward = rewardService.rewardUser(request);
        return ResponseEntity.ok(reward);
    }

    @GetMapping("/today-stocks/{userId}")
    public ResponseEntity<?>getTodaayStocks(@PathVariable Long userId){
        List<Reward>response=rewardService.getTodayRewards(userId);
        System.out.println("this is response: "+response);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/historical-inr/{userId}")
    public ResponseEntity<List<HistoricalRewardResponse>>getHistory(@PathVariable Long userId){
        return ResponseEntity.ok(rewardService.getHistory(userId));
    }

}
