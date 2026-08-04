package com.janobaf2.erp_lite.persistence.mongo.documents;

import java.time.Instant;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "catalogs")
public class CatalogDocument {

    @Id
    private String id;
    private boolean active;
    private CatalogType catalogType;
    private Instant createdAt;
    private String description;
    private List<CatalogItem> items;
    private String name;
    private Instant updatedAt;
}