package com.MyProjects.Notification.controller;

import com.MyProjects.Notification.model.NotificationEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/events")
@RequiredArgsConstructor
public class EventPublishController {

    private final KafkaTemplate<String, NotificationEvent> kafkaTemplate;

    private static final String TOPIC = "event-notification-topic";

    @PostMapping
    public String publish(@RequestBody NotificationEvent event) {
        if (event.getEventId() == null) {
            event.setEventId(UUID.randomUUID().toString());
        }

        kafkaTemplate.send(TOPIC, event.getEventId(), event);

        return "Event Published Successfully : " + event.getEventId();
    }
}
