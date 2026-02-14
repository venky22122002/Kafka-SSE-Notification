package com.MyProjects.Notification.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.service.registry.HttpServiceGroup;

import java.time.Instant;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NotificationEvent {

    private String eventId;
    private String userId;
    private String source;
    private String title;
    private String message;
    private Map<String, Object> metadata;
    private Instant timestamp;
}
