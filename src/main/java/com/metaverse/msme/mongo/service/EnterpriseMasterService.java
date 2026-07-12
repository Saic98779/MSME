package com.metaverse.msme.mongo.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.metaverse.msme.mongo.controller.EnterpriseMasterUpdateRequest;
import com.metaverse.msme.mongo.document.EnterpriseMaster;
import com.metaverse.msme.mongo.repository.EnterpriseMasterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EnterpriseMasterService {

    private final EnterpriseMasterRepository repository;
    private final ObjectMapper objectMapper;

    public List<EnterpriseMaster> getEnterprises(Boolean isDuplicate, String masterUnitName) {
        if (Boolean.TRUE.equals(isDuplicate)) {
            return repository.findByUnitNameDuplicateAndMasterUnitNameIgnoreCase(true, masterUnitName);
        }

        return repository.findByMasterUnitNameIgnoreCase(masterUnitName);
    }

    public EnterpriseMaster updateEnterpriseById(String id, EnterpriseMasterUpdateRequest request) {
        EnterpriseMaster existing = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Enterprise master record not found for id: " + id));

        EnterpriseMaster updated = objectMapper.convertValue(request, EnterpriseMaster.class);
        updated.setId(existing.getId());
        return repository.save(updated);
    }
}