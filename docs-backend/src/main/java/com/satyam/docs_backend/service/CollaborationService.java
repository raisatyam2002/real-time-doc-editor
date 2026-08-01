package com.satyam.docs_backend.service;

import com.satyam.docs_backend.dto.SocketDocumentMessage;
import com.satyam.docs_backend.session.DocumentSession;
import com.satyam.docs_backend.session.DocumentSessionManager;


import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class CollaborationService {

    private final DocumentSessionManager documentSessionManager;
    private final SimpMessagingTemplate messagingTemplate;

    public CollaborationService(
            DocumentSessionManager documentSessionManager,
            SimpMessagingTemplate messagingTemplate) {

        this.documentSessionManager = documentSessionManager;
        this.messagingTemplate = messagingTemplate;
    }

    public void handleMessage(SocketDocumentMessage message) {

        DocumentSession session =
                documentSessionManager.getOrCreateSession(message.getDocumentId());

        session.setCurrentContent(message.getContent());
        session.setDirty(true);

        messagingTemplate.convertAndSend(
                "/topic/document/" + message.getDocumentId(),
                message
        );
    }
}
