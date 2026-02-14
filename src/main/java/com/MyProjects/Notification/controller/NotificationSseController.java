package com.MyProjects.Notification.controller;

import com.MyProjects.Notification.service.SseSessionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

@RestController
@RequestMapping("/sse")
@RequiredArgsConstructor
public class NotificationSseController {

    private final SseSessionService sseService;

    @GetMapping("/connect/{clientId}")
    public SseEmitter connect(@PathVariable String clientId) {

        SseEmitter emitter = sseService.createEmitter(clientId);

        try {
            emitter.send(
                    SseEmitter.event()
                            .name("INIT")
                            .data("SSE Connected for " + clientId)
            );
        } catch (Exception ignored) {}

        return emitter;
    }
}

