package com.metaverse.msme.mongo.document;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "enterprise_master")
public class EnterpriseMaster {

    @Id
    private String id;

    @JsonProperty("identifier_number")
    private Integer identifierNumber;

    @JsonProperty("catalogue_MSME")
    private String catalogueMSME;
    @JsonProperty("catalogue_Product_name1")
    private String catalogueProductName1;
    @JsonProperty("catalogue_Unit_Status")
    private String catalogueUnitStatus;
    @JsonProperty("catalogue_address_landmark")
    private String catalogueAddressLandmark;
    @JsonProperty("catalogue_capital")
    private String catalogueCapital;
    @JsonProperty("catalogue_connection_type")
    private String catalogueConnectionType;
    @JsonProperty("catalogue_cor_addr_hou_no")
    private String catalogueCorAddrHouNo;
    @JsonProperty("catalogue_cor_addr_landmark")
    private String catalogueCorAddrLandmark;
    @JsonProperty("catalogue_cor_addr_location")
    private String catalogueCorAddrLocation;
    @JsonProperty("catalogue_cor_addr_mandal")
    private String catalogueCorAddrMandal;
    @JsonProperty("catalogue_cor_addr_mandal_other")
    private String catalogueCorAddrMandalOther;
    @JsonProperty("catalogue_cor_addr_street_name")
    private String catalogueCorAddrStreetName;
    @JsonProperty("catalogue_cor_addr_village")
    private String catalogueCorAddrVillage;
    @JsonProperty("catalogue_cor_addr_village_other")
    private String catalogueCorAddrVillageOther;
    @JsonProperty("catalogue_created_on")
    private LocalDateTime catalogueCreatedOn;
    @JsonProperty("catalogue_emp_outside_state")
    private String catalogueEmpOutsideState;
    @JsonProperty("catalogue_emp_within_district")
    private String catalogueEmpWithinDistrict;
    @JsonProperty("catalogue_emp_within_state")
    private String catalogueEmpWithinState;
    @JsonProperty("catalogue_emp_within_states")
    private String catalogueEmpWithinStates;
    @JsonProperty("catalogue_enumerator_mobile")
    private String catalogueEnumeratorMobile;
    @JsonProperty("catalogue_enumerator_name")
    private String catalogueEnumeratorName;
    @JsonProperty("catalogue_export_countries")
    private String catalogueExportCountries;
    @JsonProperty("catalogue_financing_institution")
    private String catalogueFinancingInstitution;
    @JsonProperty("catalogue_industrial_park")
    private String catalogueIndustrialPark;
    @JsonProperty("catalogue_industry_park_name")
    private String catalogueIndustryParkName;
    @JsonProperty("catalogue_is_exists")
    private Boolean catalogueIsExists;
    @JsonProperty("catalogue_is_gm_verified")
    private Boolean catalogueIsGmVerified;
    @JsonProperty("catalogue_is_team_lead_verified")
    private Boolean catalogueIsTeamLeadVerified;
    @JsonProperty("catalogue_is_unit_export")
    private Boolean catalogueIsUnitExport;
    @JsonProperty("catalogue_loan_other_scheme")
    private String catalogueLoanOtherScheme;
    @JsonProperty("catalogue_loan_scheme")
    private String catalogueLoanScheme;
    @JsonProperty("catalogue_loan_status")
    private String catalogueLoanStatus;
    @JsonProperty("catalogue_msme_generation")
    private String catalogueMsmeGeneration;
    @JsonProperty("catalogue_no_of_skilled_emp")
    private String catalogueNoOfSkilledEmp;
    @JsonProperty("catalogue_no_of_unskilled_emp")
    private String catalogueNoOfUnskilledEmp;
    @JsonProperty("catalogue_other_line_of_activity")
    private String catalogueOtherLineOfActivity;
    @JsonProperty("catalogue_other_mandal")
    private String catalogueOtherMandal;
    @JsonProperty("catalogue_other_present_status")
    private String catalogueOtherPresentStatus;
    @JsonProperty("catalogue_other_sector")
    private String catalogueOtherSector;
    @JsonProperty("catalogue_other_village")
    private String catalogueOtherVillage;
    @JsonProperty("catalogue_parent_survey_id")
    private String catalogueParentSurveyId;
    @JsonProperty("catalogue_place_if_not_park")
    private String cataloguePlaceIfNotPark;
    @JsonProperty("catalogue_present_status")
    private String cataloguePresentStatus;
    @JsonProperty("catalogue_profit_loss")
    private String catalogueProfitLoss;
    @JsonProperty("catalogue_profit_loss_number")
    private String catalogueProfitLossNumber;
    @JsonProperty("catalogue_registration_done")
    private String catalogueRegistrationDone;
    @JsonProperty("catalogue_registration_number")
    private String catalogueRegistrationNumber;
    @JsonProperty("catalogue_registration_type")
    private String catalogueRegistrationType;
    @JsonProperty("catalogue_survey_id")
    private String catalogueSurveyId;
    @JsonProperty("catalogue_unit_export")
    private String catalogueUnitExport;

    @JsonProperty("data_source")
    private String dataSource;

    @JsonProperty("ipass_approvaldate")
    private LocalDateTime ipassApprovaldate;
    @JsonProperty("ipass_iala_flag")
    private String ipassIalaFlag;
    @JsonProperty("ipass_indirect_female")
    private String ipassIndirectFemale;
    @JsonProperty("ipass_indirect_male")
    private String ipassIndirectMale;
    @JsonProperty("ipass_reg_no")
    private String ipassRegNo;
    @JsonProperty("ipass_uid_no")
    private String ipassUidNo;

    @JsonProperty("master_address")
    private String masterAddress;
    @JsonProperty("master_address_house_no")
    private String masterAddressHouseNo;
    @JsonProperty("master_address_location")
    private String masterAddressLocation;
    @JsonProperty("master_address_street_name")
    private String masterAddressStreetName;
    @JsonProperty("master_comm_district")
    private String masterCommDistrict;
    @JsonProperty("master_commencement_date")
    private LocalDateTime masterCommencementDate;
    @JsonProperty("master_differently_abled")
    private String masterDifferentlyAbled;
    @JsonProperty("master_district")
    private String masterDistrict;
    @JsonProperty("master_email")
    private String masterEmail;
    @JsonProperty("master_investment_lakhs")
    private Integer masterInvestmentLakhs;
    @JsonProperty("master_latitude")
    private Double masterLatitude;
    @JsonProperty("master_lineofactivity")
    private String masterLineofactivity;
    @JsonProperty("master_longitude")
    private Double masterLongitude;
    @JsonProperty("master_mandal")
    private String masterMandal;
    @JsonProperty("master_manf_item_quantity")
    private String masterManfItemQuantity;
    @JsonProperty("master_manf_item_quantity_unit")
    private String masterManfItemQuantityUnit;
    @JsonProperty("master_mobile")
    private Long masterMobile;
    @JsonProperty("master_msme_category")
    private String masterMsmeCategory;
    @JsonProperty("master_msme_constitution")
    private String masterMsmeConstitution;
    @JsonProperty("master_msme_type")
    private String masterMsmeType;
    @JsonProperty("master_name_of_enterprenuer")
    private String masterNameOfEnterprenuer;
    @JsonProperty("master_no_of_employees")
    private Integer masterNoOfEmployees;
    @JsonProperty("master_no_of_females")
    private Integer masterNoOfFemales;
    @JsonProperty("master_no_of_male_emp")
    private Integer masterNoOfMaleEmp;
    @JsonProperty("master_pincode")
    private Integer masterPincode;
    @JsonProperty("master_pollution_category")
    private String masterPollutionCategory;
    @JsonProperty("master_product_name")
    private String masterProductName;
    @JsonProperty("master_raw_material")
    private String masterRawMaterial;
    @JsonProperty("master_raw_material_qty")
    private String masterRawMaterialQty;
    @JsonProperty("master_raw_material_unit")
    private String masterRawMaterialUnit;
    @JsonProperty("master_sector")
    private String masterSector;
    @JsonProperty("master_sl_no")
    private Long masterSlNo;
    @JsonProperty("master_social_category")
    private String masterSocialCategory;
    @JsonProperty("master_turnover")
    private Integer masterTurnover;
    @Field("master_unit_name")
    @JsonProperty("master_unit_name")
    private String masterUnitName;
    @JsonProperty("master_village")
    private String masterVillage;
    @JsonProperty("master_women_enterprenuer")
    private String masterWomenEnterprenuer;

    @JsonProperty("strict_duplicate_key")
    private String strictDuplicateKey;

    @JsonProperty("udyam_createdate")
    private String udyamCreatedate;
    @JsonProperty("udyam_createdate1")
    private String udyamCreatedate1;
    @JsonProperty("udyam_dic")
    private String udyamDic;
    @JsonProperty("udyam_gender")
    private String udyamGender;
    @JsonProperty("udyam_incorporation_date")
    private LocalDateTime udyamIncorporationDate;
    @JsonProperty("udyam_nic_5_digit_code")
    private List<UdyamNic5DigitCode> udyamNic5DigitCode;
    @JsonProperty("udyam_previousemnumber")
    private String udyamPreviousemnumber;
    @JsonProperty("udyam_previousemtype")
    private String udyamPreviousemtype;
    @JsonProperty("udyam_state")
    private Integer udyamState;
    @JsonProperty("udyam_udyam_registration_no")
    private String udyamUdyamRegistrationNo;
    @JsonProperty("udyam_year_month")
    private String udyamYearMonth;

    @JsonProperty("master_unit_name_original")
    private String masterUnitNameOriginal;
    @JsonProperty("master_unit_name_clean")
    private String masterUnitNameClean;
    @JsonProperty("master_unit_name_key")
    private String masterUnitNameKey;

    @JsonProperty("unit_name_occurrences")
    private Integer unitNameOccurrences;
    @JsonProperty("unit_name_duplicate")
    private Boolean unitNameDuplicate;

    private String districtAllotted;

    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UdyamNic5DigitCode {
        @JsonProperty("NIC5DigitId")
        private String nic5DigitId;

        @JsonProperty("Description")
        private String description;
    }
}
