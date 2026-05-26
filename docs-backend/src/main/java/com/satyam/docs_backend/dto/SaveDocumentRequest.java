package com.satyam.docs_backend.dto;

import com.fasterxml.jackson.databind.JsonNode;

public class SaveDocumentRequest {

    private JsonNode content;

    public JsonNode getContent() {
        return content;
    }

    public void setContent(JsonNode content) {
        this.content = content;
    }
}
