package com.fitness.iaservice.Service;

import com.fitness.iaservice.Model.Activity;
import com.fitness.iaservice.Model.Recommendation;
import com.fitness.iaservice.Repository.RecommendationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class ActivityMessageListener {
    private static final Logger log = LoggerFactory.getLogger(ActivityMessageListener.class);

    private ActivityIaService aiService;
    private RecommendationRepository recommendationRepository;

    public ActivityMessageListener(ActivityIaService aiService, RecommendationRepository recommendationRepository) {
        this.aiService = aiService;
        this.recommendationRepository = recommendationRepository;
    }

    @RabbitListener(queues = "activity.queue")
    public void processActivity(Activity activity) {
        try {
            log.info("Received activity for processing: {}", activity.getId());
//          log.info("Generated Recommendation: {}", aiService.generateRecommendation(activity));
            Recommendation recommendation = aiService.generateRecommendation(activity);
            recommendationRepository.save(recommendation);
        } catch (Exception e) {
            log.error("Error processing activity: ", e);
        }
    }
}
