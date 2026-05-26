package com.satyam.docs_backend.controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.satyam.docs_backend.dto.SaveDocumentRequest;
import com.satyam.docs_backend.entity.Document;
import com.satyam.docs_backend.service.DocumentService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.JsonProcessingException;

@RestController
@RequestMapping("/documents")
public class DocumentController {

    @Autowired
    private DocumentService service;

    @PutMapping("/{id}")
    public ResponseEntity<?> saveDocument(
            @PathVariable UUID id,
            @RequestBody SaveDocumentRequest request
    ) throws JsonProcessingException {

        // ObjectMapper mapper = new ObjectMapper();

        // String content =
        //     mapper.writeValueAsString(request.getContent());
    	JsonNode content = request.getContent();

    	service.saveDocument(id, content);



        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public Document getDocument(
            @PathVariable UUID id
    ) {
        return service.getDocument(id);
    }
}