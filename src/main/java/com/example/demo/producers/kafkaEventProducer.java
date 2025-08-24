package com.example.demo.producers;

import com.example.demo.config.KafkaProducerConfig;
import com.example.demo.events.FollowCountEvent;
import com.example.demo.events.ViewCountEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
@RequiredArgsConstructor
public class kafkaEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishViewCountEvent(ViewCountEvent viewCountEvent) {
        kafkaTemplate.send(KafkaProducerConfig.TOPIC_NAME, viewCountEvent.getTargetId(), viewCountEvent) // (topic, key, message)
                .whenComplete((result, err) -> {
                    if(err != null) {
                        System.out.println("Error publishing view count event: " + err.getMessage());
                    }
                });
    }

    public void publishFollowCountEvent(FollowCountEvent followCountEvent) {

        kafkaTemplate.send(KafkaProducerConfig.FOLLOW_COUNT_TOPIC, followCountEvent.getFollowerId(), followCountEvent) // (topic, key, message)
                .whenComplete((result, err) -> {
                    if(err != null) {
                        System.out.println("Error publishing follow count event: " + err.getMessage());
                    }
                });

    }

}
