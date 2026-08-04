package com.janobaf2.erp_lite.persistence.mongo.documents;

import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;

import java.math.BigDecimal;
import java.util.List;

public record CatalogItemMetadata(
        String icon,
        String color,
        @Field(targetType = FieldType.DECIMAL128)
        BigDecimal fee,
        List<String> nextStatuses) {
}