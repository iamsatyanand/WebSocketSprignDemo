package com.satyanand.ChatSpringServerWebSocket.controller;

import com.satyanand.ChatSpringServerWebSocket.dto.SendMessageRequestDTO;
import com.satyanand.ChatSpringServerWebSocket.dto.SendMessageResponseDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
@Slf4j
public class ChatController {

    @MessageMapping("/messages/send")
    @SendTo("/topic/messages")
    public SendMessageResponseDTO sendMessage(SendMessageRequestDTO request){
        log.info("Received message content: {}, sender: {}", request.getContent(), request.getSender());
        return SendMessageResponseDTO.builder()
                .content("Message received successfully from "+request.getSender() +" : "+request.getContent())
                .sender(request.getSender())
                .build();
    }


//    TODO: start integrating DB, one on one chat/add to group/group chats(send messages real time) etc etc/ create rooms/broadcast messages to all
//    think login is required or not
}
