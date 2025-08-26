package com.fitness.activityservice.Dto;

import com.fitness.activityservice.Model.ActivityType;

import java.time.LocalDateTime;
import java.util.Map;

public class ActivityResponse {
        private String id;
        private String userId;
        private ActivityType activityType;
        private Integer duration;
        private Integer caloriesBurned;
        private LocalDateTime startTime;
        private Map<String, Object> addtionalMetrics;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

    public ActivityResponse(String id, String userId, ActivityType activityType, Integer duration, Integer caloriesBurned, LocalDateTime startTime, Map<String, Object> addtionalMetrics, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.userId = userId;
        this.activityType = activityType;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
        this.startTime = startTime;
        this.addtionalMetrics = addtionalMetrics;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public ActivityResponse() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public ActivityType getActivityType() {
        return activityType;
    }

    public void setActivityType(ActivityType activityType) {
        this.activityType = activityType;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

    public Integer getCaloriesBurned() {
        return caloriesBurned;
    }

    public void setCaloriesBurned(Integer caloriesBurned) {
        this.caloriesBurned = caloriesBurned;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public Map<String, Object> getAddtionalMetrics() {
        return addtionalMetrics;
    }

    public void setAddtionalMetrics(Map<String, Object> addtionalMetrics) {
        this.addtionalMetrics = addtionalMetrics;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
