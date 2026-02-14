package com.MyProjects.Notification.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
@Slf4j
public class SseSessionService {

    private final Map<String, SseEmitter> emitters = new ConcurrentHashMap<>();

    private static final long SSE_TIMEOUT = 0L; // infinite timeout

    public SseEmitter createEmitter(String clientId) {

        SseEmitter emitter = new SseEmitter(SSE_TIMEOUT);

        emitters.put(clientId, emitter);
        log.info("SSE Client Connected : {}", clientId);

        emitter.onCompletion(() -> removeEmitter(clientId));
        emitter.onTimeout(() -> removeEmitter(clientId));
        emitter.onError(e -> removeEmitter(clientId));

        return emitter;
    }

    public void sendEvent(String clientId, Object event) {

        SseEmitter emitter = emitters.get(clientId);

        if (emitter == null) {
            log.warn("No SSE emitter found for client {}", clientId);
            return;
        }

        try {
            emitter.send(
                    SseEmitter.event()
                            .name("NOTIFICATION")
                            .data(event)
            );
        } catch (IOException e) {
            log.error("Error sending SSE event to {}", clientId);
            removeEmitter(clientId);
        }
    }

    public void broadcast(Object event) {
        emitters.forEach((clientId, emitter) -> sendEvent(clientId, event));
    }

    private void removeEmitter(String clientId) {
        emitters.remove(clientId);
        log.info("SSE Client Disconnected : {}", clientId);
    }
}
