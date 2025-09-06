package com.fitness.activityservice.Service;

import com.fitness.activityservice.Dto.ActivityRequest;
import com.fitness.activityservice.Dto.ActivityResponse;
import com.fitness.activityservice.Model.Activity;
import com.fitness.activityservice.Repository.ActivityRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ActivityService {
    private static final Logger log = LoggerFactory.getLogger(ActivityService.class);

    private ActivityRepository activityRepository;
    private UserValidationService userValidationService;
    private RabbitTemplate rabbitTemplate;

    public ActivityService(ActivityRepository activityRepository, UserValidationService userValidationService, RabbitTemplate rabbitTemplate) {
        this.activityRepository = activityRepository;
        this.userValidationService = userValidationService;
        this.rabbitTemplate = rabbitTemplate;
    }

    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.routing.key}")
    private String routing;

    public ActivityResponse trackActivity(ActivityRequest request) {
        Activity activity = new Activity();

        boolean isUserValid = userValidationService.validateUser(request.getUserId());
        if (!isUserValid) throw new RuntimeException("Invalid User: " + request.getUserId());

        activity.setUserId(request.getUserId());
        activity.setActivityType(request.getActivityType());
        activity.setDuration(request.getDuration());
        activity.setCaloriesBurned(request.getCaloriesBurned());
        activity.setStartTime(request.getStartTime());
        activity.setAddtionalMetrics(request.getAdditionalMetrics());

        Activity savedActivity = activityRepository.save(activity);

        // Publish to rabbitmq for AI processing
        try {
            rabbitTemplate.convertAndSend(exchange, routing, activity);
        } catch(Exception e) {
            log.error("Failed to publish activity to RabbitMQ: ", e);
        }

        return mapToResponse(savedActivity);
    }

    public List<ActivityResponse> getUserActivities(String userId) {
         List<Activity> activities = activityRepository.findByUserId(userId);

         // using the auxiliary method for convert every item
         return activities.stream().map(this::mapToResponse).toList();
    }

    public ActivityResponse getActivityById(String activityId) {
         return activityRepository.findById(activityId).map(this::mapToResponse)
                .orElseThrow(() -> new RuntimeException("activity id no found " + activityId));
    }

    private ActivityResponse mapToResponse(Activity activity) {
        ActivityResponse response = new ActivityResponse();

        response.setId(activity.getId());
        response.setUserId(activity.getUserId());
        response.setActivityType(activity.getActivityType());
        response.setDuration(activity.getDuration());
        response.setCaloriesBurned(activity.getCaloriesBurned());
        response.setStartTime(activity.getStartTime());
        response.setAddtionalMetrics(activity.getAddtionalMetrics());
        response.setCreatedAt(activity.getCreatedAt());
        response.setUpdatedAt(activity.getUpdatedAt());

        return response;
    }
}
