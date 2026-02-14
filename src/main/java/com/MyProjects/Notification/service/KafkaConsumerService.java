package com.MyProjects.Notification.service;

import com.MyProjects.Notification.model.NotificationEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class KafkaConsumerService {

    private final SseSessionService sseSessionService;

    @KafkaListener(
            topics = "event-notification-topic",
            groupId = "notification-group",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consume(NotificationEvent event) {

        log.info("Event Consumed from Kafka : {}", event);

        // Route based on target
        String targetClient;

        if ("WEB".equalsIgnoreCase(event.getSource())) {
            targetClient = "web-client";
        } else if ("MOBILE".equalsIgnoreCase(event.getSource())) {
            targetClient = "mobile-client";
        } else {
            log.warn("Unknown target: {}", event.getSource());
            return;
        }

        sseSessionService.sendEvent(targetClient, event);
    }
}