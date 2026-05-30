package com.satyanand.ChatSpringServerWebSocket.controller;

import com.satyanand.ChatSpringServerWebSocket.dto.SendMessageRequestDTO;
import com.satyanand.ChatSpringServerWebSocket.dto.SendMessageResponseDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.stereotype.Controller;

@Controller
@Slf4j
public class ChatController {

    @MessageMapping("/messages/send")
    public SendMessageResponseDTO sendMessage(SendMessageRequestDTO request){
        log.info("Received message content: {}, sender: {}", request.getContent(), request.getSender());
        return SendMessageResponseDTO.builder().content("Message received successfully").build();
    }
}
