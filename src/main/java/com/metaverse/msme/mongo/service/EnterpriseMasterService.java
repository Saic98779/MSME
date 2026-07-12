package com.metaverse.msme.mongo.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.metaverse.msme.mongo.controller.EnterpriseMasterDynamicFilterRequest;
import com.metaverse.msme.mongo.controller.EnterpriseMasterUpdateRequest;
import com.metaverse.msme.mongo.document.EnterpriseMaster;
import com.metaverse.msme.mongo.repository.EnterpriseMasterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class EnterpriseMasterService {

    private final EnterpriseMasterRepository repository;
    private final ObjectMapper objectMapper;
    private final MongoTemplate mongoTemplate;

    public List<EnterpriseMaster> getEnterprises(Boolean isDuplicate, String masterUnitName) {
        if (Boolean.TRUE.equals(isDuplicate)) {
            return repository.findByUnitNameDuplicateAndMasterUnitNameIgnoreCase(true, masterUnitName);
        }

        return repository.findByMasterUnitNameIgnoreCase(masterUnitName);
    }

    public Page<EnterpriseMaster> getAllEnterprises(Integer page, Integer size) {
        int safePage = page != null && page >= 0 ? page : 0;
        int safeSize = size != null && size > 0 ? size : 10;
        Pageable pageable = PageRequest.of(safePage, safeSize);

        return repository.findAll(pageable);
    }

    public Page<EnterpriseMaster> getEnterprisesByFilters(EnterpriseMasterDynamicFilterRequest request) {
        int safePage = request != null && request.getPage() != null && request.getPage() >= 0 ? request.getPage() : 0;
        int safeSize = request != null && request.getSize() != null && request.getSize() > 0 ? request.getSize() : 10;
        Pageable pageable = PageRequest.of(safePage, safeSize);

        Query query = new Query();
        List<Criteria> criteria = new ArrayList<>();
        if (request != null && request.getFilters() != null) {
            for (Map.Entry<String, Object> entry : request.getFilters().entrySet()) {
                String fieldName = entry.getKey();
                Object value = entry.getValue();
                if (!StringUtils.hasText(fieldName) || value == null) {
                    continue;
                }
                if (!isValidEnterpriseField(fieldName)) {
                    continue;
                }
                criteria.add(buildCriteria(fieldName, value));
            }
        }

        if (!criteria.isEmpty()) {
            query.addCriteria(new Criteria().andOperator(criteria.toArray(new Criteria[0])));
        }

        long totalElements = mongoTemplate.count(Query.of(query).limit(-1).skip(-1), EnterpriseMaster.class);
        query.with(pageable);
        List<EnterpriseMaster> content = mongoTemplate.find(query, EnterpriseMaster.class);
        return new PageImpl<>(content, pageable, totalElements);
    }

    public EnterpriseMaster updateEnterpriseById(String id, EnterpriseMasterUpdateRequest request) {
        EnterpriseMaster existing = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Enterprise master record not found for id: " + id));

        EnterpriseMaster updated = objectMapper.convertValue(request, EnterpriseMaster.class);
        updated.setId(existing.getId());
        return repository.save(updated);
    }

    private Criteria buildCriteria(String fieldName, Object value) {
        if (value instanceof String stringValue) {
            if (StringUtils.hasText(stringValue)) {
                return Criteria.where(fieldName).regex("^" + escapeRegex(stringValue) + "$", "i");
            }
            return Criteria.where(fieldName).is(stringValue);
        }

        if (value instanceof Number number) {
            Field field = getEnterpriseField(fieldName);
            if (field != null && isNumericField(field.getType())) {
                Object converted = convertNumber(number, field.getType());
                return Criteria.where(fieldName).is(converted);
            }
            return Criteria.where(fieldName).is(number);
        }

        if (value instanceof Boolean || value instanceof LocalDateTime) {
            return Criteria.where(fieldName).is(value);
        }

        return Criteria.where(fieldName).is(value);
    }

    private boolean isValidEnterpriseField(String fieldName) {
        return getEnterpriseField(fieldName) != null;
    }

    private Field getEnterpriseField(String fieldName) {
        try {
            return EnterpriseMaster.class.getDeclaredField(fieldName);
        } catch (NoSuchFieldException ex) {
            return null;
        }
    }

    private boolean isNumericField(Class<?> type) {
        return type == Integer.class || type == Long.class || type == Double.class || type == Float.class || type == Short.class || type == Byte.class;
    }

    private Object convertNumber(Number value, Class<?> targetType) {
        if (targetType == Integer.class) {
            return value.intValue();
        }
        if (targetType == Long.class) {
            return value.longValue();
        }
        if (targetType == Double.class) {
            return value.doubleValue();
        }
        if (targetType == Float.class) {
            return value.floatValue();
        }
        if (targetType == Short.class) {
            return value.shortValue();
        }
        if (targetType == Byte.class) {
            return value.byteValue();
        }
        return value;
    }

    private String escapeRegex(String value) {
        return value.replace("\\", "\\\\")
                .replace(".", "\\.")
                .replace("*", "\\*")
                .replace("+", "\\+")
                .replace("?", "\\?")
                .replace("^", "\\^")
                .replace("$", "\\$")
                .replace("{", "\\{")
                .replace("}", "\\}")
                .replace("(", "\\(")
                .replace(")", "\\)")
                .replace("|", "\\|")
                .replace("[", "\\[")
                .replace("]", "\\]");
    }
}