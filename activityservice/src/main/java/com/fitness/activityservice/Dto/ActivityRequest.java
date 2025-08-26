package com.fitness.activityservice.Dto;

import com.fitness.activityservice.Model.ActivityType;

import java.time.LocalDateTime;
import java.util.Map;

public record ActivityRequest(
        String userId,
        ActivityType activityType,
        Integer duration,
        Integer caloriesBurned,
        LocalDateTime startTime,
        Map<String, Object> additionalMetrics
) {}
