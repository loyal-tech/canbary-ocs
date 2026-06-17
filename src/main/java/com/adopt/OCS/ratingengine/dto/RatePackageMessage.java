package com.adopt.OCS.ratingengine.dto;

import com.adopt.OCS.ratingengine.enums.RoundingMode;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Data
@Getter
@Setter
public class RatePackageMessage {
    private Long id;
    private String packageName;
    private Boolean isDeleted = false;
    private String rate;
    private String serviceType;
    private String rateUnit;
    private RoundingMode roundingMode;
    private LocalDateTime effectiveDate;
    private LocalDateTime expiryDate;
}
