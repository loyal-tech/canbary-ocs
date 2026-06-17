package com.adopt.OCS.ratingengine.dto;

import com.adopt.OCS.ratingengine.model.RatedRecord;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CustomerRatedRecordSummary {

    private Integer customerId;
    private String username;
    private BigDecimal totalCharge;
    private List<RatedRecord> ratedRecords;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
}
