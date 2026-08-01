package com.satyam.docs_backend.session;

import java.time.Instant;
import java.util.UUID;
import java.util.Set;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.Data;


@Data
public class DocumentSession {
    private UUID documentId;

    private JsonNode currentContent;

    private boolean dirty;

    private Instant lastModified;


}
