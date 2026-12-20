package com.uiu.uiushuttle.websocket;

import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class UpdatesBroadcaster {

    private final SimpMessagingTemplate template;

    public UpdatesBroadcaster(SimpMessagingTemplate template) {
        this.template = template;
    }

    // Single topic, type field distinguishes what changed (schedule / queue / status)
    public void send(String type, Object payload) {
        template.convertAndSend("/topic/updates", Map.of("type", type, "payload", payload));
    }
}