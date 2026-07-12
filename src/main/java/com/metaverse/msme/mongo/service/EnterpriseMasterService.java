package com.metaverse.msme.mongo.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.metaverse.msme.mongo.controller.EnterpriseMasterDynamicFilterRequest;
import com.metaverse.msme.mongo.controller.EnterpriseMasterUpdateRequest;
import com.metaverse.msme.mongo.document.EnterpriseMaster;
import com.metaverse.msme.mongo.repository.EnterpriseMasterRepository;
import lombok.RequiredArgsConstructor;
import org.bson.Document;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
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
        List<Criteria> criteria = buildCriteriaList(request);
        if (!criteria.isEmpty()) {
            query.addCriteria(new Criteria().andOperator(criteria.toArray(new Criteria[0])));
        }

        long totalElements = mongoTemplate.count(Query.of(query).limit(-1).skip(-1), EnterpriseMaster.class);
        query.with(pageable);
        List<Document> rawDocuments = mongoTemplate.find(query, Document.class, "enterprise_master");
        List<EnterpriseMaster> content = rawDocuments.stream().map(this::convertEnterpriseDocument).toList();
        return new PageImpl<>(content, pageable, totalElements);
    }

    public EnterpriseMaster updateEnterpriseById(String id, EnterpriseMasterUpdateRequest request) {
        EnterpriseMaster existing = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Enterprise master record not found for id: " + id));

        EnterpriseMaster updated = objectMapper.convertValue(request, EnterpriseMaster.class);
        updated.setId(existing.getId());
        return repository.save(updated);
    }

    private List<Criteria> buildCriteriaList(EnterpriseMasterDynamicFilterRequest request) {
        List<Criteria> criteria = new ArrayList<>();
        if (request == null || request.getFilters() == null) {
            return criteria;
        }

        for (Map.Entry<String, Object> entry : request.getFilters().entrySet()) {
            Criteria criteriaForEntry = buildCriteriaForEntry(entry);
            if (criteriaForEntry != null) {
                criteria.add(criteriaForEntry);
            }
        }
        return criteria;
    }

    private Criteria buildCriteriaForEntry(Map.Entry<String, Object> entry) {
        String fieldName = entry.getKey();
        Object value = entry.getValue();
        if (!StringUtils.hasText(fieldName) || value == null) {
            return null;
        }

        String mongoFieldName = resolveMongoFieldName(fieldName);
        if (mongoFieldName == null) {
            return null;
        }
        return buildCriteria(mongoFieldName, value);
    }

    private String resolveMongoFieldName(String fieldName) {
        try {
            java.lang.reflect.Field javaField = EnterpriseMaster.class.getDeclaredField(fieldName);
            Field mongoField = javaField.getAnnotation(Field.class);
            return mongoField != null && StringUtils.hasText(mongoField.value()) ? mongoField.value() : fieldName;
        } catch (NoSuchFieldException ex) {
            return null;
        }
    }

    private EnterpriseMaster convertEnterpriseDocument(Document document) {
        EnterpriseMaster enterprise = new EnterpriseMaster();
        enterprise.setId(document.getObjectId("_id") != null ? document.getObjectId("_id").toHexString() : document.getString("_id"));
        enterprise.setIdentifierNumber(asInteger(document.get("identifier_number")));
        enterprise.setCatalogueMSME(asString(document.get("catalogue_MSME")));
        enterprise.setCatalogueProductName1(asString(document.get("catalogue_Product_name1")));
        enterprise.setCatalogueUnitStatus(asString(document.get("catalogue_Unit_Status")));
        enterprise.setCatalogueAddressLandmark(asString(document.get("catalogue_address_landmark")));
        enterprise.setCatalogueCapital(asString(document.get("catalogue_capital")));
        enterprise.setCatalogueConnectionType(asString(document.get("catalogue_connection_type")));
        enterprise.setCatalogueCorAddrHouNo(asString(document.get("catalogue_cor_addr_hou_no")));
        enterprise.setCatalogueCorAddrLandmark(asString(document.get("catalogue_cor_addr_landmark")));
        enterprise.setCatalogueCorAddrLocation(asString(document.get("catalogue_cor_addr_location")));
        enterprise.setCatalogueCorAddrMandal(asString(document.get("catalogue_cor_addr_mandal")));
        enterprise.setCatalogueCorAddrMandalOther(asString(document.get("catalogue_cor_addr_mandal_other")));
        enterprise.setCatalogueCorAddrStreetName(asString(document.get("catalogue_cor_addr_street_name")));
        enterprise.setCatalogueCorAddrVillage(asString(document.get("catalogue_cor_addr_village")));
        enterprise.setCatalogueCorAddrVillageOther(asString(document.get("catalogue_cor_addr_village_other")));
        enterprise.setCatalogueCreatedOn(asLocalDateTime(document.get("catalogue_created_on")));
        enterprise.setCatalogueEmpOutsideState(asString(document.get("catalogue_emp_outside_state")));
        enterprise.setCatalogueEmpWithinDistrict(asString(document.get("catalogue_emp_within_district")));
        enterprise.setCatalogueEmpWithinState(asString(document.get("catalogue_emp_within_state")));
        enterprise.setCatalogueEmpWithinStates(asString(document.get("catalogue_emp_within_states")));
        enterprise.setCatalogueEnumeratorMobile(asString(document.get("catalogue_enumerator_mobile")));
        enterprise.setCatalogueEnumeratorName(asString(document.get("catalogue_enumerator_name")));
        enterprise.setCatalogueExportCountries(asString(document.get("catalogue_export_countries")));
        enterprise.setCatalogueFinancingInstitution(asString(document.get("catalogue_financing_institution")));
        enterprise.setCatalogueIndustrialPark(asString(document.get("catalogue_industrial_park")));
        enterprise.setCatalogueIndustryParkName(asString(document.get("catalogue_industry_park_name")));
        enterprise.setCatalogueIsExists(asBoolean(document.get("catalogue_is_exists")));
        enterprise.setCatalogueIsGmVerified(asBoolean(document.get("catalogue_is_gm_verified")));
        enterprise.setCatalogueIsTeamLeadVerified(asBoolean(document.get("catalogue_is_team_lead_verified")));
        enterprise.setCatalogueIsUnitExport(asBoolean(document.get("catalogue_is_unit_export")));
        enterprise.setCatalogueLoanOtherScheme(asString(document.get("catalogue_loan_other_scheme")));
        enterprise.setCatalogueLoanScheme(asString(document.get("catalogue_loan_scheme")));
        enterprise.setCatalogueLoanStatus(asString(document.get("catalogue_loan_status")));
        enterprise.setCatalogueMsmeGeneration(asString(document.get("catalogue_msme_generation")));
        enterprise.setCatalogueNoOfSkilledEmp(asString(document.get("catalogue_no_of_skilled_emp")));
        enterprise.setCatalogueNoOfUnskilledEmp(asString(document.get("catalogue_no_of_unskilled_emp")));
        enterprise.setCatalogueOtherLineOfActivity(asString(document.get("catalogue_other_line_of_activity")));
        enterprise.setCatalogueOtherMandal(asString(document.get("catalogue_other_mandal")));
        enterprise.setCatalogueOtherPresentStatus(asString(document.get("catalogue_other_present_status")));
        enterprise.setCatalogueOtherSector(asString(document.get("catalogue_other_sector")));
        enterprise.setCatalogueOtherVillage(asString(document.get("catalogue_other_village")));
        enterprise.setCatalogueParentSurveyId(asString(document.get("catalogue_parent_survey_id")));
        enterprise.setCataloguePlaceIfNotPark(asString(document.get("catalogue_place_if_not_park")));
        enterprise.setCataloguePresentStatus(asString(document.get("catalogue_present_status")));
        enterprise.setCatalogueProfitLoss(asString(document.get("catalogue_profit_loss")));
        enterprise.setCatalogueProfitLossNumber(asString(document.get("catalogue_profit_loss_number")));
        enterprise.setCatalogueRegistrationDone(asString(document.get("catalogue_registration_done")));
        enterprise.setCatalogueRegistrationNumber(asString(document.get("catalogue_registration_number")));
        enterprise.setCatalogueRegistrationType(asString(document.get("catalogue_registration_type")));
        enterprise.setCatalogueSurveyId(asString(document.get("catalogue_survey_id")));
        enterprise.setCatalogueUnitExport(asString(document.get("catalogue_unit_export")));
        enterprise.setDataSource(asString(document.get("data_source")));
        enterprise.setIpassApprovaldate(asLocalDateTime(document.get("ipass_approvaldate")));
        enterprise.setIpassIalaFlag(asString(document.get("ipass_iala_flag")));
        enterprise.setIpassIndirectFemale(asString(document.get("ipass_indirect_female")));
        enterprise.setIpassIndirectMale(asString(document.get("ipass_indirect_male")));
        enterprise.setIpassRegNo(asString(document.get("ipass_reg_no")));
        enterprise.setIpassUidNo(asString(document.get("ipass_uid_no")));
        enterprise.setMasterAddress(asString(document.get("master_address")));
        enterprise.setMasterAddressHouseNo(asString(document.get("master_address_house_no")));
        enterprise.setMasterAddressLocation(asString(document.get("master_address_location")));
        enterprise.setMasterAddressStreetName(asString(document.get("master_address_street_name")));
        enterprise.setMasterCommDistrict(asString(document.get("master_comm_district")));
        enterprise.setMasterCommencementDate(asLocalDateTime(document.get("master_commencement_date")));
        enterprise.setMasterDifferentlyAbled(asString(document.get("master_differently_abled")));
        enterprise.setMasterDistrict(asString(document.get("master_district")));
        enterprise.setMasterEmail(asString(document.get("master_email")));
        enterprise.setMasterInvestmentLakhs(asInteger(document.get("master_investment_lakhs")));
        enterprise.setMasterLatitude(asDouble(document.get("master_latitude")));
        enterprise.setMasterLineofactivity(asString(document.get("master_lineofactivity")));
        enterprise.setMasterLongitude(asDouble(document.get("master_longitude")));
        enterprise.setMasterMandal(asString(document.get("master_mandal")));
        enterprise.setMasterManfItemQuantity(asString(document.get("master_manf_item_quantity")));
        enterprise.setMasterManfItemQuantityUnit(asString(document.get("master_manf_item_quantity_unit")));
        enterprise.setMasterMobile(asLong(document.get("master_mobile")));
        enterprise.setMasterMsmeCategory(asString(document.get("master_msme_category")));
        enterprise.setMasterMsmeConstitution(asString(document.get("master_msme_constitution")));
        enterprise.setMasterMsmeType(asString(document.get("master_msme_type")));
        enterprise.setMasterNameOfEnterprenuer(asString(document.get("master_name_of_enterprenuer")));
        enterprise.setMasterNoOfEmployees(asInteger(document.get("master_no_of_employees")));
        enterprise.setMasterNoOfFemales(asInteger(document.get("master_no_of_females")));
        enterprise.setMasterNoOfMaleEmp(asInteger(document.get("master_no_of_male_emp")));
        enterprise.setMasterPincode(asInteger(document.get("master_pincode")));
        enterprise.setMasterPollutionCategory(asString(document.get("master_pollution_category")));
        enterprise.setMasterProductName(asString(document.get("master_product_name")));
        enterprise.setMasterRawMaterial(asString(document.get("master_raw_material")));
        enterprise.setMasterRawMaterialQty(asString(document.get("master_raw_material_qty")));
        enterprise.setMasterRawMaterialUnit(asString(document.get("master_raw_material_unit")));
        enterprise.setMasterSector(asString(document.get("master_sector")));
        enterprise.setMasterSlNo(asLong(document.get("master_sl_no")));
        enterprise.setMasterSocialCategory(asString(document.get("master_social_category")));
        enterprise.setMasterTurnover(asInteger(document.get("master_turnover")));
        enterprise.setMasterUnitName(asString(document.get("master_unit_name")));
        enterprise.setMasterVillage(asString(document.get("master_village")));
        enterprise.setMasterWomenEnterprenuer(asString(document.get("master_women_enterprenuer")));
        enterprise.setStrictDuplicateKey(asString(document.get("strict_duplicate_key")));
        enterprise.setUdyamCreatedate(asString(document.get("udyam_createdate")));
        enterprise.setUdyamCreatedate1(asString(document.get("udyam_createdate1")));
        enterprise.setUdyamDic(asString(document.get("udyam_dic")));
        enterprise.setUdyamGender(asString(document.get("udyam_gender")));
        enterprise.setUdyamIncorporationDate(asLocalDateTime(document.get("udyam_incorporation_date")));
        enterprise.setUdyamPreviousemnumber(asString(document.get("udyam_previousemnumber")));
        enterprise.setUdyamPreviousemtype(asString(document.get("udyam_previousemtype")));
        enterprise.setUdyamState(asInteger(document.get("udyam_state")));
        enterprise.setUdyamUdyamRegistrationNo(asString(document.get("udyam_udyam_registration_no")));
        enterprise.setUdyamYearMonth(asString(document.get("udyam_year_month")));
        enterprise.setMasterUnitNameOriginal(asString(document.get("master_unit_name_original")));
        enterprise.setMasterUnitNameClean(asString(document.get("master_unit_name_clean")));
        enterprise.setMasterUnitNameKey(asString(document.get("master_unit_name_key")));
        enterprise.setUnitNameOccurrences(asInteger(document.get("unit_name_occurrences")));
        enterprise.setUnitNameDuplicate(asBoolean(document.get("unit_name_duplicate")));
        enterprise.setDistrictAllotted(asString(document.get("District allotted")));
        return enterprise;
    }

    private String asString(Object value) {
        return value == null ? null : String.valueOf(value);
    }

    private Integer asInteger(Object value) {
        if (value instanceof Number number) {
            return number.intValue();
        }
        if (value instanceof String stringValue && StringUtils.hasText(stringValue)) {
            try {
                return Integer.valueOf(stringValue.trim());
            } catch (NumberFormatException ignored) {
                return null;
            }
        }
        return null;
    }

    private Long asLong(Object value) {
        if (value instanceof Number number) {
            return number.longValue();
        }
        if (value instanceof String stringValue && StringUtils.hasText(stringValue)) {
            try {
                return Long.valueOf(stringValue.trim());
            } catch (NumberFormatException ignored) {
                return null;
            }
        }
        return null;
    }

    private Double asDouble(Object value) {
        if (value instanceof Number number) {
            return number.doubleValue();
        }
        if (value instanceof String stringValue && StringUtils.hasText(stringValue)) {
            try {
                return Double.valueOf(stringValue.trim());
            } catch (NumberFormatException ignored) {
                return null;
            }
        }
        return null;
    }

    private Boolean asBoolean(Object value) {
        if (value instanceof Boolean bool) {
            return bool;
        }
        if (value instanceof String stringValue && StringUtils.hasText(stringValue)) {
            return Boolean.valueOf(stringValue.trim());
        }
        return null;
    }

    private LocalDateTime asLocalDateTime(Object value) {
        if (value == null) {
            return null;
        }
        if (value instanceof LocalDateTime localDateTime) {
            return localDateTime;
        }
        if (value instanceof java.util.Date date) {
            return LocalDateTime.ofInstant(date.toInstant(), java.time.ZoneId.systemDefault());
        }
        if (value instanceof String stringValue && StringUtils.hasText(stringValue)) {
            String trimmed = stringValue.trim();
            try {
                return LocalDateTime.parse(trimmed);
            } catch (DateTimeParseException ignored) {
                try {
                    return OffsetDateTime.parse(trimmed).toLocalDateTime();
                } catch (DateTimeParseException ignored2) {
                    try {
                        return ZonedDateTime.parse(trimmed).toLocalDateTime();
                    } catch (DateTimeParseException ignored3) {
                        try {
                            return LocalDateTime.parse(trimmed, DateTimeFormatter.ofPattern("M/d/yyyy H:mm"));
                        } catch (DateTimeParseException ignored4) {
                            return null;
                        }
                    }
                }
            }
        }
        return null;
    }

    private Criteria buildCriteria(String fieldName, Object value) {
        if (value instanceof String stringValue) {
            String trimmedValue = stringValue.trim();
            if (StringUtils.hasText(trimmedValue)) {
                return Criteria.where(fieldName).regex(".*" + escapeRegex(trimmedValue) + ".*", "i");
            }
            return Criteria.where(fieldName).is(stringValue);
        }

        if (value instanceof Number number) {
            java.lang.reflect.Field field = getEnterpriseField(fieldName);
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

    private java.lang.reflect.Field getEnterpriseField(String fieldName) {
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
