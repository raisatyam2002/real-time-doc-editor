package com.satyam.docs_backend.session;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.satyam.docs_backend.entity.Document;
import com.satyam.docs_backend.service.DocumentService;

@Service
public class DocumentSessionManager {

       private final DocumentService documentService;
    private final ConcurrentHashMap<UUID, DocumentSession> sessions =
            new ConcurrentHashMap<>();
    public DocumentSessionManager(DocumentService documentService) {
        this.documentService = documentService;
    }


    public DocumentSession getOrCreateSession(UUID documentId) {
    return sessions.computeIfAbsent(documentId, id -> {

        Document document = documentService.getDocument(id);

        DocumentSession session = new DocumentSession();

        session.setDocumentId(id);
        session.setCurrentContent(document.getContent());
        session.setDirty(false);

        return session;
    });
}


    public void removeSession(UUID documentId) {
        // TODO
    }

    public void markDirty(UUID documentId) {
        // TODO
        DocumentSession session = sessions.get(documentId);

    if (session != null) {
        session.setDirty(true);
    }
    }

    // public List<DocumentSession> getDirtySessions() {
    //     // TODO
    // }
}