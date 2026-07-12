package com.metaverse.msme.mongo.service;

import com.metaverse.msme.mongo.document.MongoCustomerNote;
import com.metaverse.msme.mongo.repository.MongoCustomerNoteRepository;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class MongoCustomerNoteService {

    private final MongoCustomerNoteRepository repository;

    public MongoCustomerNoteService(MongoCustomerNoteRepository repository) {
        this.repository = repository;
    }

    public MongoCustomerNote create(MongoCustomerNote note) {
        if (note == null) {
            throw new IllegalArgumentException("Note payload is required");
        }
        if (!StringUtils.hasText(note.getReferenceId())) {
            throw new IllegalArgumentException("referenceId is required");
        }
        note.setId(null);
        note.setCreatedAt(LocalDateTime.now());
        note.setUpdatedAt(LocalDateTime.now());
        return repository.save(note);
    }

    public List<MongoCustomerNote> findByReferenceId(String referenceId) {
        if (!StringUtils.hasText(referenceId)) {
            throw new IllegalArgumentException("referenceId is required");
        }
        return repository.findByReferenceIdOrderByCreatedAtDesc(referenceId.trim());
    }

    public Optional<MongoCustomerNote> getLatest(String referenceId) {
        if (!StringUtils.hasText(referenceId)) {
            throw new IllegalArgumentException("referenceId is required");
        }
        return repository.findTopByReferenceIdOrderByCreatedAtDesc(referenceId.trim());
    }
}

