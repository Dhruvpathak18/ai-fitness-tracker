package com.fitness.aiservice.service;

import com.fitness.aiservice.RecommendationRepository;
import com.fitness.aiservice.model.Activity;
import com.fitness.aiservice.model.Recommendations;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class ActivityMessageListener {
    private final RecommendationRepository recommendationRepository;
    private final ActivityAIService activityAiService;
    @KafkaListener(topics = "${kafka.topic.name}",groupId = "activity-processor-group")
    public void processedActivity(Activity activity){
        log.info(" Received activity for Processing :{}",activity.getUserId());
        Recommendations recommendations=activityAiService.generateRecommendations(activity);
        recommendationRepository.save(recommendations);

    }

}
