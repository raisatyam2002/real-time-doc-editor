package com.satyam.docs_backend.dto;

import java.util.UUID;

import com.fasterxml.jackson.databind.JsonNode;

import lombok.Data;

@Data
public class SocketDocumentMessage {

    private UUID documentId;

    private JsonNode content;
    
    private String clientId;
}