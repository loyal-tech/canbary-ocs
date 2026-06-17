package com.adopt.OCS.ratingengine.model;

import com.adopt.OCS.ratingengine.enums.ServiceType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "tblm_rate_package")
public class RatePackage {

    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "rate_package_id")
    private Long id;

    @Column(name = "package_name", nullable = false, unique = true, length = 100)
    private String packageName;

//    @Enumerated(EnumType.STRING)
    @Column(name = "service_type", nullable = false)
    private String serviceType;

    // Audit Fields
    @Column(name = "created_by", length = 50)
    private String createdBy;

    @Column(name = "created_date")
    private LocalDateTime createdDate = LocalDateTime.now();

    @Column(name = "modified_by", length = 50)
    private String modifiedBy;

    @Column(name = "modified_date")
    private LocalDateTime modifiedDate = LocalDateTime.now();

    @Column(name = "is_deleted", columnDefinition = "Boolean default false", nullable = false)
    private Boolean isDeleted = false;

    @PreUpdate
    public void preUpdate() {
        this.modifiedDate = LocalDateTime.now();
    }

    public Long getPrimaryKey() {
        return id;
    }

    public void setDeleteFlag(boolean deleteFlag) {
        this.isDeleted = deleteFlag;
    }

    public boolean getDeleteFlag() {
        return  this.isDeleted;
    }

    @Column(name = "is_pulse_applied", nullable = false)
    private Boolean isPulseApplied = false;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "pulse_id", nullable = false, foreignKey = @ForeignKey(name = "fk_rate_package_pulse"))
    private PulseManagement pulse;

    @Column(name = "rate_per_pulse", nullable = false, precision = 10, scale = 2)
    private Double ratePerPulse;

    @Column(name = "base_data_limit")
    private Double baseDataLimit;

    @Column(name = "quota_unit", length = 20)
    private String quotaUnit;

    @Column(name = "overage_rate_per_pulse", precision = 10, scale = 2)
    private Double overageRatePerPulse;

    @Column(name = "rounding_mode", nullable = false, length = 20)
    private String roundingMode;

    @Transient
    private String consumedPulses;
}
