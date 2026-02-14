package com.MyProjects.Notification.service;

import com.MyProjects.Notification.config.KafkaProducerConfig;
import com.MyProjects.Notification.model.NotificationEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaProducerService {

    @Autowired
    private final KafkaTemplate<String, NotificationEvent> kafkaTemplate;

    private static final String TOPIC = "event-notification-topic";

    public void publishEvent(NotificationEvent event) {

        kafkaTemplate.send(TOPIC, event.getEventId(), event).whenComplete((result, ex) -> {
                    if (ex == null) {
                        log.info("Event Published → Topic={}, Key={}",
                                TOPIC, event.getEventId());
                    } else {
                        log.error("Kafka Publish Failed", ex);
                    }
                });
    }
}
