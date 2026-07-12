package com.metaverse.msme.mongo.controller;

import com.metaverse.msme.mongo.document.EnterpriseMaster;
import com.metaverse.msme.mongo.service.EnterpriseMasterService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/enterprise-master")
@RequiredArgsConstructor
public class EnterpriseMasterController {

    private final EnterpriseMasterService service;

    @GetMapping
    public ResponseEntity<List<EnterpriseMaster>> getEnterprises(
            @RequestParam(required = false) Boolean isDuplicate,
            @RequestParam String masterUnitName) {

        return ResponseEntity.ok(
                service.getEnterprises(isDuplicate, masterUnitName));
    }

    @GetMapping("/all")
    public ResponseEntity<EnterpriseMasterPageResponse> getAllEnterprises(
            @RequestParam(required = false, defaultValue = "0") Integer page,
            @RequestParam(required = false, defaultValue = "10") Integer size) {

        var results = service.getAllEnterprises(page, size);
        EnterpriseMasterPageResponse response = EnterpriseMasterPageResponse.builder()
                .content(results.getContent())
                .pageNumber(results.getNumber())
                .pageSize(results.getSize())
                .totalElements(results.getTotalElements())
                .totalPages(results.getTotalPages())
                .build();

        return ResponseEntity.ok(response);
    }

    @PostMapping("/search")
    public ResponseEntity<EnterpriseMasterDynamicFilterResponse> searchEnterprises(
            @RequestBody EnterpriseMasterDynamicFilterRequest request) {

        var results = service.getEnterprisesByFilters(request);
        EnterpriseMasterDynamicFilterResponse response = EnterpriseMasterDynamicFilterResponse.builder()
                .content(results.getContent())
                .pageNumber(results.getNumber())
                .pageSize(results.getSize())
                .totalElements(results.getTotalElements())
                .totalPages(results.getTotalPages())
                .build();

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EnterpriseMaster> updateEnterpriseById(
            @PathVariable String id,
            @RequestBody EnterpriseMasterUpdateRequest request) {

        return ResponseEntity.ok(service.updateEnterpriseById(id, request));
    }
}