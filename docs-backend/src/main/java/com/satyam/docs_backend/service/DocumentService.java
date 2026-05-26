package com.satyam.docs_backend.service;

import java.time.LocalDateTime;
import java.util.UUID;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.JsonNode;
import com.satyam.docs_backend.entity.Document;
import com.satyam.docs_backend.repository.DocumentRepository;

@Service
public class DocumentService {

    @Autowired
    private DocumentRepository repository;

    public Document saveDocument(UUID id, JsonNode content) {

        Document document =
            repository.findById(id)
                .orElse(new Document());

        document.setId(id); // ✅ fixed
        document.setContent(content);
        document.setUpdatedAt(LocalDateTime.now());

        if (document.getCreatedAt() == null) {
            document.setCreatedAt(LocalDateTime.now());
        }

        return repository.save(document);
    }

    public Document getDocument(UUID id) {
        return repository.findById(id)
                .orElseThrow();
    }
}