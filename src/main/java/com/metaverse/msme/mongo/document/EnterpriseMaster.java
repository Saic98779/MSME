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

    private Integer identifierNumber;

    private String catalogueMSME;
    private String catalogueProductName1;
    private String catalogueUnitStatus;
    private String catalogueAddressLandmark;
    private String catalogueCapital;
    private String catalogueConnectionType;
    private String catalogueCorAddrHouNo;
    private String catalogueCorAddrLandmark;
    private String catalogueCorAddrLocation;
    private String catalogueCorAddrMandal;
    private String catalogueCorAddrMandalOther;
    private String catalogueCorAddrStreetName;
    private String catalogueCorAddrVillage;
    private String catalogueCorAddrVillageOther;
    private LocalDateTime catalogueCreatedOn;
    private String catalogueEmpOutsideState;
    private String catalogueEmpWithinDistrict;
    private String catalogueEmpWithinState;
    private String catalogueEmpWithinStates;
    private String catalogueEnumeratorMobile;
    private String catalogueEnumeratorName;
    private String catalogueExportCountries;
    private String catalogueFinancingInstitution;
    private String catalogueIndustrialPark;
    private String catalogueIndustryParkName;
    private Boolean catalogueIsExists;
    private Boolean catalogueIsGmVerified;
    private Boolean catalogueIsTeamLeadVerified;
    private Boolean catalogueIsUnitExport;
    private String catalogueLoanOtherScheme;
    private String catalogueLoanScheme;
    private String catalogueLoanStatus;
    private String catalogueMsmeGeneration;
    private String catalogueNoOfSkilledEmp;
    private String catalogueNoOfUnskilledEmp;
    private String catalogueOtherLineOfActivity;
    private String catalogueOtherMandal;
    private String catalogueOtherPresentStatus;
    private String catalogueOtherSector;
    private String catalogueOtherVillage;
    private String catalogueParentSurveyId;
    private String cataloguePlaceIfNotPark;
    private String cataloguePresentStatus;
    private String catalogueProfitLoss;
    private String catalogueProfitLossNumber;
    private String catalogueRegistrationDone;
    private String catalogueRegistrationNumber;
    private String catalogueRegistrationType;
    private String catalogueSurveyId;
    private String catalogueUnitExport;

    private String dataSource;

    private LocalDateTime ipassApprovaldate;
    private String ipassIalaFlag;
    private String ipassIndirectFemale;
    private String ipassIndirectMale;
    private String ipassRegNo;
    private String ipassUidNo;

    private String masterAddress;
    private String masterAddressHouseNo;
    private String masterAddressLocation;
    private String masterAddressStreetName;
    private String masterCommDistrict;
    private LocalDateTime masterCommencementDate;
    private String masterDifferentlyAbled;
    private String masterDistrict;
    private String masterEmail;
    private Integer masterInvestmentLakhs;
    private Double masterLatitude;
    private String masterLineofactivity;
    private Double masterLongitude;
    private String masterMandal;
    private String masterManfItemQuantity;
    private String masterManfItemQuantityUnit;
    private Long masterMobile;
    private String masterMsmeCategory;
    private String masterMsmeConstitution;
    private String masterMsmeType;
    private String masterNameOfEnterprenuer;
    private Integer masterNoOfEmployees;
    private Integer masterNoOfFemales;
    private Integer masterNoOfMaleEmp;
    private Integer masterPincode;
    private String masterPollutionCategory;
    private String masterProductName;
    private String masterRawMaterial;
    private String masterRawMaterialQty;
    private String masterRawMaterialUnit;
    private String masterSector;
    private Long masterSlNo;
    private String masterSocialCategory;
    private Integer masterTurnover;
    @Field("master_unit_name")
    private String masterUnitName;
    private String masterVillage;
    private String masterWomenEnterprenuer;

    private String strictDuplicateKey;

    private String udyamCreatedate;
    private String udyamCreatedate1;
    private String udyamDic;
    private String udyamGender;
    private LocalDateTime udyamIncorporationDate;
    private List<UdyamNic5DigitCode> udyamNic5DigitCode;
    private String udyamPreviousemnumber;
    private String udyamPreviousemtype;
    private Integer udyamState;
    private String udyamUdyamRegistrationNo;
    private String udyamYearMonth;

    private String masterUnitNameOriginal;
    private String masterUnitNameClean;
    private String masterUnitNameKey;

    private Integer unitNameOccurrences;
//    @Field("unit_name_duplicate")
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
