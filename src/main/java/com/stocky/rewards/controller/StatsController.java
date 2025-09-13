package com.stocky.rewards.controller;

import com.stocky.rewards.dto.StatsResponse;
import com.stocky.rewards.service.StatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/stats")
public class StatsController {

    @Autowired
    StatsService statsService;

    @GetMapping("/{userId}")
    public ResponseEntity<StatsResponse> getStats(@PathVariable Long userId) {
        StatsResponse response = statsService.getUserStats(userId);

        return ResponseEntity.ok(response);
    }
}
