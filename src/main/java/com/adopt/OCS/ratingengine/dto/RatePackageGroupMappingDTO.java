package com.adopt.OCS.ratingengine.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RatePackageGroupMappingDTO {
    private Long id;
    private String checkedItem;
    private Long groupId;
    private Long ratePackageId;
    private LocalDateTime effectiveDate;
    private LocalDateTime expiryDate;
}
