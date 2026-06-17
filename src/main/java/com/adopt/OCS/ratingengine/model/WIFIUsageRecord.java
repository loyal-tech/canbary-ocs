//package com.adopt.OCS.ratingengine.model;
//
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//import javax.persistence.*;
//import java.math.BigDecimal;
//import java.time.LocalDateTime;
//
//@Entity
//@Table(name = "tblt_wifi_usage_record")
//@Data
//@AllArgsConstructor
//@NoArgsConstructor
//public class WIFIUsageRecord {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    // Request Info
//    @Column(nullable = false, length = 100)
//    private String username;
//
//    @Column(nullable = false)
//    private double quotaUsed;
//
//    @Column(length = 45)
//    private String nasIp;
//
//    private long timestamp;
//
//    @Column(length = 100)
//    private String requestId;
//
//    // Response Info
//    @Column(precision = 10, scale = 2)
//    private BigDecimal totalQuota;
//
//    @Column(length = 10)
//    private String quotaUnit;
//
//    @Column(precision = 10, scale = 2)
//    private BigDecimal usedQuota;
//
//    @Column(precision = 10, scale = 2)
//    private BigDecimal remainingQuota;
//
//    @Column(precision = 10, scale = 2)
//    private BigDecimal overUsage;
//
//    @Column(precision = 5, scale = 2)
//    private BigDecimal usagePercentage;
//
//    private boolean isOverLimit;
//
//    @Column(name = "recorded_at", nullable = false)
//    private LocalDateTime recordedAt = LocalDateTime.now();
//}
