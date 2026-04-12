package com.java6.lab8.controller;

import com.java6.lab8.model.ChatMessage;
import com.java6.lab8.model.ChatMessage.MessageType;
import com.java6.lab8.service.OnlineUserService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

    private final OnlineUserService onlineUserService;

    public ChatController(OnlineUserService onlineUserService) {
        this.onlineUserService = onlineUserService;
    }

    @MessageMapping("/chat.send")
    @SendTo("/topic/public")
    public ChatMessage sendMessage(@Payload ChatMessage message) {
        if (message.getType() == null) {
            message.setType(MessageType.CHAT);
        }
        message.setUsers(onlineUserService.getUsers());
        return message;
    }

    @MessageMapping("/username")
    @SendTo("/topic/public")
    public ChatMessage registerUser(@Payload ChatMessage message, SimpMessageHeaderAccessor headerAccessor) {
        String username = message.getSender();
        if (headerAccessor.getSessionAttributes() != null) {
            headerAccessor.getSessionAttributes().put("username", username);
        }
        onlineUserService.add(username);
        ChatMessage response = new ChatMessage();
        response.setType(MessageType.JOIN);
        response.setSender(username);
        response.setUsers(onlineUserService.getUsers());
        response.setContent(onlineUserService.getUsersAsContent());
        return response;
    }
}
