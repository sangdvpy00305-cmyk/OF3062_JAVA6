package com.java6.lab8.event;

import com.java6.lab8.model.ChatMessage;
import com.java6.lab8.model.ChatMessage.MessageType;
import com.java6.lab8.service.OnlineUserService;
import java.util.Map;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

@Component
public class WebSocketEventListener {

    private final OnlineUserService onlineUserService;
    private final SimpMessagingTemplate messagingTemplate;

    public WebSocketEventListener(OnlineUserService onlineUserService, SimpMessagingTemplate messagingTemplate) {
        this.onlineUserService = onlineUserService;
        this.messagingTemplate = messagingTemplate;
    }

    @EventListener
    public void handleWebSocketDisconnectListener(SessionDisconnectEvent event) {
        StompHeaderAccessor headerAccessor = StompHeaderAccessor.wrap(event.getMessage());
        Map<String, Object> sessionAttributes = headerAccessor.getSessionAttributes();
        if (sessionAttributes == null) {
            return;
        }
        Object usernameAttr = sessionAttributes.get("username");
        if (usernameAttr == null) {
            return;
        }
        String username = usernameAttr.toString();
        onlineUserService.remove(username);
        ChatMessage response = new ChatMessage();
        response.setType(MessageType.LEAVE);
        response.setSender(username);
        response.setUsers(onlineUserService.getUsers());
        response.setContent(onlineUserService.getUsersAsContent());
        messagingTemplate.convertAndSend("/topic/public", response);
    }
}
