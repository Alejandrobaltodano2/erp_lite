package com.janobaf2.erp_lite.persistence.mongo.documents;

import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "audit_logs")
public class AuditLogDocument {

    @Id
    private ObjectId id;
    private String className;
    private String endpoint;
    private String errorMessage;
    private Long executionTimeMs;
    private String ipAddress;
    private String methodName;
    private boolean success;
    private Instant timestamp;
    private String userId;
}