package com.metaverse.msme.mongo.document;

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

    @Field("identifier_number")
    private Integer identifierNumber;

    @Field("catalogue_MSME")
    private String catalogueMSME;
    @Field("catalogue_Product_name1")
    private String catalogueProductName1;
    @Field("catalogue_Unit_Status")
    private String catalogueUnitStatus;
    @Field("catalogue_address_landmark")
    private String catalogueAddressLandmark;
    @Field("catalogue_capital")
    private String catalogueCapital;
    @Field("catalogue_connection_type")
    private String catalogueConnectionType;
    @Field("catalogue_cor_addr_hou_no")
    private String catalogueCorAddrHouNo;
    @Field("catalogue_cor_addr_landmark")
    private String catalogueCorAddrLandmark;
    @Field("catalogue_cor_addr_location")
    private String catalogueCorAddrLocation;
    @Field("catalogue_cor_addr_mandal")
    private String catalogueCorAddrMandal;
    @Field("catalogue_cor_addr_mandal_other")
    private String catalogueCorAddrMandalOther;
    @Field("catalogue_cor_addr_street_name")
    private String catalogueCorAddrStreetName;
    @Field("catalogue_cor_addr_village")
    private String catalogueCorAddrVillage;
    @Field("catalogue_cor_addr_village_other")
    private String catalogueCorAddrVillageOther;
    @Field("catalogue_created_on")
    private LocalDateTime catalogueCreatedOn;
    @Field("catalogue_emp_outside_state")
    private String catalogueEmpOutsideState;
    @Field("catalogue_emp_within_district")
    private String catalogueEmpWithinDistrict;
    @Field("catalogue_emp_within_state")
    private String catalogueEmpWithinState;
    @Field("catalogue_emp_within_states")
    private String catalogueEmpWithinStates;
    @Field("catalogue_enumerator_mobile")
    private String catalogueEnumeratorMobile;
    @Field("catalogue_enumerator_name")
    private String catalogueEnumeratorName;
    @Field("catalogue_export_countries")
    private String catalogueExportCountries;
    @Field("catalogue_financing_institution")
    private String catalogueFinancingInstitution;
    @Field("catalogue_industrial_park")
    private String catalogueIndustrialPark;
    @Field("catalogue_industry_park_name")
    private String catalogueIndustryParkName;
    @Field("catalogue_is_exists")
    private Boolean catalogueIsExists;
    @Field("catalogue_is_gm_verified")
    private Boolean catalogueIsGmVerified;
    @Field("catalogue_is_team_lead_verified")
    private Boolean catalogueIsTeamLeadVerified;
    @Field("catalogue_is_unit_export")
    private Boolean catalogueIsUnitExport;
    @Field("catalogue_loan_other_scheme")
    private String catalogueLoanOtherScheme;
    @Field("catalogue_loan_scheme")
    private String catalogueLoanScheme;
    @Field("catalogue_loan_status")
    private String catalogueLoanStatus;
    @Field("catalogue_msme_generation")
    private String catalogueMsmeGeneration;
    @Field("catalogue_no_of_skilled_emp")
    private String catalogueNoOfSkilledEmp;
    @Field("catalogue_no_of_unskilled_emp")
    private String catalogueNoOfUnskilledEmp;
    @Field("catalogue_other_line_of_activity")
    private String catalogueOtherLineOfActivity;
    @Field("catalogue_other_mandal")
    private String catalogueOtherMandal;
    @Field("catalogue_other_present_status")
    private String catalogueOtherPresentStatus;
    @Field("catalogue_other_sector")
    private String catalogueOtherSector;
    @Field("catalogue_other_village")
    private String catalogueOtherVillage;
    @Field("catalogue_parent_survey_id")
    private String catalogueParentSurveyId;
    @Field("catalogue_place_if_not_park")
    private String cataloguePlaceIfNotPark;
    @Field("catalogue_present_status")
    private String cataloguePresentStatus;
    @Field("catalogue_profit_loss")
    private String catalogueProfitLoss;
    @Field("catalogue_profit_loss_number")
    private String catalogueProfitLossNumber;
    @Field("catalogue_registration_done")
    private String catalogueRegistrationDone;
    @Field("catalogue_registration_number")
    private String catalogueRegistrationNumber;
    @Field("catalogue_registration_type")
    private String catalogueRegistrationType;
    @Field("catalogue_survey_id")
    private String catalogueSurveyId;
    @Field("catalogue_unit_export")
    private String catalogueUnitExport;

    @Field("data_source")
    private String dataSource;

    @Field("ipass_approvaldate")
    private LocalDateTime ipassApprovaldate;
    @Field("ipass_iala_flag")
    private String ipassIalaFlag;
    @Field("ipass_indirect_female")
    private String ipassIndirectFemale;
    @Field("ipass_indirect_male")
    private String ipassIndirectMale;
    @Field("ipass_reg_no")
    private String ipassRegNo;
    @Field("ipass_uid_no")
    private String ipassUidNo;

    @Field("master_address")
    private String masterAddress;
    @Field("master_address_house_no")
    private String masterAddressHouseNo;
    @Field("master_address_location")
    private String masterAddressLocation;
    @Field("master_address_street_name")
    private String masterAddressStreetName;
    @Field("master_comm_district")
    private String masterCommDistrict;
    @Field("master_commencement_date")
    private LocalDateTime masterCommencementDate;
    @Field("master_differently_abled")
    private String masterDifferentlyAbled;
    @Field("master_district")
    private String masterDistrict;
    @Field("master_email")
    private String masterEmail;
    @Field("master_investment_lakhs")
    private Integer masterInvestmentLakhs;
    @Field("master_latitude")
    private Double masterLatitude;
    @Field("master_lineofactivity")
    private String masterLineofactivity;
    @Field("master_longitude")
    private Double masterLongitude;
    @Field("master_mandal")
    private String masterMandal;
    @Field("master_manf_item_quantity")
    private String masterManfItemQuantity;
    @Field("master_manf_item_quantity_unit")
    private String masterManfItemQuantityUnit;
    @Field("master_mobile")
    private Long masterMobile;
    @Field("master_msme_category")
    private String masterMsmeCategory;
    @Field("master_msme_constitution")
    private String masterMsmeConstitution;
    @Field("master_msme_type")
    private String masterMsmeType;
    @Field("master_name_of_enterprenuer")
    private String masterNameOfEnterprenuer;
    @Field("master_no_of_employees")
    private Integer masterNoOfEmployees;
    @Field("master_no_of_females")
    private Integer masterNoOfFemales;
    @Field("master_no_of_male_emp")
    private Integer masterNoOfMaleEmp;
    @Field("master_pincode")
    private Integer masterPincode;
    @Field("master_pollution_category")
    private String masterPollutionCategory;
    @Field("master_product_name")
    private String masterProductName;
    @Field("master_raw_material")
    private String masterRawMaterial;
    @Field("master_raw_material_qty")
    private String masterRawMaterialQty;
    @Field("master_raw_material_unit")
    private String masterRawMaterialUnit;
    @Field("master_sector")
    private String masterSector;
    @Field("master_sl_no")
    private Long masterSlNo;
    @Field("master_social_category")
    private String masterSocialCategory;
    @Field("master_turnover")
    private Integer masterTurnover;
    @Field("master_unit_name")
    private String masterUnitName;
    @Field("master_village")
    private String masterVillage;
    @Field("master_women_enterprenuer")
    private String masterWomenEnterprenuer;

    @Field("strict_duplicate_key")
    private String strictDuplicateKey;

    @Field("udyam_createdate")
    private String udyamCreatedate;
    @Field("udyam_createdate1")
    private String udyamCreatedate1;
    @Field("udyam_dic")
    private String udyamDic;
    @Field("udyam_gender")
    private String udyamGender;
    @Field("udyam_incorporation_date")
    private LocalDateTime udyamIncorporationDate;
    @Field("udyam_nic_5_digit_code")
    private List<UdyamNic5DigitCode> udyamNic5DigitCode;
    @Field("udyam_previousemnumber")
    private String udyamPreviousemnumber;
    @Field("udyam_previousemtype")
    private String udyamPreviousemtype;
    @Field("udyam_state")
    private Integer udyamState;
    @Field("udyam_udyam_registration_no")
    private String udyamUdyamRegistrationNo;
    @Field("udyam_year_month")
    private String udyamYearMonth;

    @Field("master_unit_name_original")
    private String masterUnitNameOriginal;
    @Field("master_unit_name_clean")
    private String masterUnitNameClean;
    @Field("master_unit_name_key")
    private String masterUnitNameKey;

    @Field("unit_name_occurrences")
    private Integer unitNameOccurrences;
    @Field("unit_name_duplicate")
    private Boolean unitNameDuplicate;

    @Field("District allotted")
    private String districtAllotted;

    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UdyamNic5DigitCode {
        @Field("NIC5DigitId")
        private String nic5DigitId;

        @Field("Description")
        private String description;
    }
}
