package com.fitness.activityservice.Model;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Objects;

@Document(collection = "activities")
public class Activity {
    @Id
    private String id;
    private String userId;
    private ActivityType activityType;
    private Integer duration;
    private Integer caloriesBurned;
    private LocalDateTime startTime;
    @Field("metrics")
    private Map<String, Object> addtionalMetrics;

    @CreatedDate
    private LocalDateTime createdAt;
    @LastModifiedDate
    private LocalDateTime updatedAt;

    public Activity(String id, String userId, ActivityType activityType, Integer duration, Integer caloriesBurned, LocalDateTime startTime, Map<String, Object> addtionalMetrics, LocalDateTime createdAt, LocalDateTime updatedAt) {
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

    public Activity() {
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

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Activity activity = (Activity) o;
        return Objects.equals(id, activity.id) && Objects.equals(userId, activity.userId) && Objects.equals(activityType, activity.activityType) && Objects.equals(duration, activity.duration) && Objects.equals(caloriesBurned, activity.caloriesBurned) && Objects.equals(startTime, activity.startTime) && Objects.equals(addtionalMetrics, activity.addtionalMetrics) && Objects.equals(createdAt, activity.createdAt) && Objects.equals(updatedAt, activity.updatedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, userId, activityType, duration, caloriesBurned, startTime, addtionalMetrics, createdAt, updatedAt);
    }
}
