package com.janobaf2.erp_lite.persistence.mongo.repositories;

import com.janobaf2.erp_lite.persistence.mongo.documents.CatalogDocument;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CatalogRepository extends MongoRepository<CatalogDocument, String> {
}
