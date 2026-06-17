package com.adopt.OCS.ratingengine.dto;

import com.adopt.OCS.ratingengine.model.PulseManagement;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import javax.persistence.Column;
import java.time.LocalDateTime;

@Data
@Getter
@Setter
public class RatePackageDTO {

    private Long id;

    private String packageName;

    private String serviceType;

    private String rate;

    private String rateUnit; // e.g., GB

    private String roundingMode; // UPPER or DEFAULT

    private LocalDateTime  effectiveDate;

    private LocalDateTime  expiryDate;

    // Audit Fields
    private String createdBy;

    private LocalDateTime  createdDate;

    private String modifiedBy;

    private LocalDateTime  modifiedDate;

    private Long pulseManagement;

    private Double ratePerPulse;

    private Double baseDataLimit;

    private String quotaUnit;

    private Double overageRatePerPulse;
}
