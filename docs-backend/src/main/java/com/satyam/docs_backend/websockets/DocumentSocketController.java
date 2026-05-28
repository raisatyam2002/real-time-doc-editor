package com.satyam.docs_backend.websockets;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import com.satyam.docs_backend.dto.SocketDocumentMessage;

@Controller
public class DocumentSocketController {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/document")
    public void handleDocumentChange(
            SocketDocumentMessage message
    ) {

        System.out.println(
                "Received update for document: "
                + message.getDocumentId()
        );

        // Broadcast update
        messagingTemplate.convertAndSend(
                "/topic/document/" + message.getDocumentId(),
                message
        );
    }
}