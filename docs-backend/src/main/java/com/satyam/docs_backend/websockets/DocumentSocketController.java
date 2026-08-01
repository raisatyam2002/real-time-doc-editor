package com.satyam.docs_backend.websockets;


import org.springframework.messaging.handler.annotation.MessageMapping;

import org.springframework.stereotype.Controller;

import com.satyam.docs_backend.dto.SocketDocumentMessage;
import com.satyam.docs_backend.service.CollaborationService;

@Controller
public class DocumentSocketController {

    private final CollaborationService collaborationService;
    public DocumentSocketController(CollaborationService collaborationService){
        this.collaborationService=collaborationService;
    }
   
    @MessageMapping("/document")
    public void handleDocumentChange(
            SocketDocumentMessage message
    ) {

        System.out.println(
                "Received update for document: "
                + message.getDocumentId()
        );

        // // Broadcast update
        // messagingTemplate.convertAndSend(
        //         "/topic/document/" + message.getDocumentId(),
        //         message
        // );
        collaborationService.handleMessage(message);
    }
}