package com.fitness.iaservice.Model;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Document(collection = "recommendations")
public class Recommendation {
    @Id
    private String id;
    private String activityId;
    private String userId;
    private String activityType;
    private String recommendations;
    private List<String> improvements;
    private List<String> suggestions;
    private List<String> safety;
    @CreatedDate
    private LocalDateTime createdAt;

    public Recommendation() {
    }

    private Recommendation(Builder builder) {
        this.activityId = builder.activityId;
        this.userId = builder.userId;
        this.activityType = builder.activityType;
        this.recommendations = builder.recommendations;
        this.improvements = builder.improvements;
        this.suggestions = builder.suggestions;
        this.safety = builder.safety;
        this.createdAt = builder.createdAt;
    }

    public Recommendation(String id, String activityId, String userId, String activityType, String recommendations, List<String> improvements, List<String> suggestions, List<String> safety, LocalDateTime createdAt) {
        this.id = id;
        this.activityId = activityId;
        this.userId = userId;
        this.activityType = activityType;
        this.recommendations = recommendations;
        this.improvements = improvements;
        this.suggestions = suggestions;
        this.safety = safety;
        this.createdAt = createdAt;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getActivityId() {
        return activityId;
    }

    public void setActivityId(String activityId) {
        this.activityId = activityId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getActivityType() {
        return activityType;
    }

    public void setActivityType(String activityType) {
        this.activityType = activityType;
    }

    public String getRecommendations() {
        return recommendations;
    }

    public void setRecommendations(String recommendations) {
        this.recommendations = recommendations;
    }

    public List<String> getImprovements() {
        return improvements;
    }

    public void setImprovements(List<String> improvements) {
        this.improvements = improvements;
    }

    public List<String> getSuggestions() {
        return suggestions;
    }

    public void setSuggestions(List<String> suggestions) {
        this.suggestions = suggestions;
    }

    public List<String> getSafety() {
        return safety;
    }

    public void setSafety(List<String> safety) {
        this.safety = safety;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Recommendation that = (Recommendation) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

// classe "Builder" static para construir um padrão de projeto builder.
    public static class Builder {
        private String activityId;
        private String userId;
        private String activityType;
        private String recommendations;
        private List<String> improvements;
        private List<String> suggestions;
        private List<String> safety;
        private LocalDateTime createdAt;

        public Builder activityId(String activityId) {
            this.activityId = activityId;
            return this;
        }

        public Builder userId(String userId) {
            this.userId = userId;
            return this;
        }

        public Builder activityType(String activityType) {
            this.activityType = activityType;
            return this;
        }

        public Builder recommendations(String recommendations) {
            this.recommendations = recommendations;
            return this;
        }

        public Builder improvements(List<String> improvements) {
            this.improvements = improvements;
            return this;
        }

        public Builder suggestions(List<String> suggestions) {
            this.suggestions = suggestions;
            return this;
        }

        public Builder safety(List<String> safety) {
            this.safety = safety;
            return this;
        }

        public Builder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Recommendation build() {
            return new Recommendation(this);
        }

        @Override
        public String toString() {
            return "Builder{" +
                    "activityId='" + activityId + '\'' +
                    ", userId='" + userId + '\'' +
                    ", activityType='" + activityType + '\'' +
                    ", recommendations='" + recommendations + '\'' +
                    ", improvements=" + improvements +
                    ", suggestions=" + suggestions +
                    ", safety=" + safety +
                    ", createdAt=" + createdAt +
                    '}';
        }
    }
}



