package com.metaverse.msme.mongo.repository;

import java.util.Optional;
import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.metaverse.msme.mongo.document.MongoCustomerNote;


public interface MongoCustomerNoteRepository extends MongoRepository<MongoCustomerNote, String> {
    Optional<MongoCustomerNote> findTopByReferenceIdOrderByCreatedAtDesc(String referenceId);

    List<MongoCustomerNote> findByReferenceIdOrderByCreatedAtDesc(String referenceId);
}


