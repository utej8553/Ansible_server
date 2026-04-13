package com.example.bitlabbackend.WebSocket;

import org.springframework.stereotype.Component;
import org.springframework.web.socket.*;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class QnxWebSocketHandler extends TextWebSocketHandler {

    private final Map<String, WebSocketSession> sessions = new ConcurrentHashMap<>();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        String buildId = session.getUri().getPath().split("/")[3];
        sessions.put(buildId, session);
    }

    public void send(String buildId, String message) {
        try {
            WebSocketSession session = sessions.get(buildId);
            if (session != null && session.isOpen()) {
                session.sendMessage(new TextMessage(message));
            }
        } catch (Exception ignored) {}
    }
}