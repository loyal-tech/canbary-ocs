package com.adopt.OCS.ratingengine.enging;

import com.adopt.OCS.entity.CustPlanMappping;
import com.adopt.OCS.entity.PostpaidPlan;
import com.adopt.OCS.ratingengine.constants.CheckpointConstants;
import com.adopt.OCS.ratingengine.constants.RatingConstants;
import com.adopt.OCS.ratingengine.dto.AAARecordMessage;
import com.adopt.OCS.ratingengine.model.*;
import com.adopt.OCS.ratingengine.registry.RatePackageGroupMappingRegistry;
import com.adopt.OCS.ratingengine.registry.RatePackageRegistry;
import com.adopt.OCS.ratingengine.repos.AAARecordRepository;
import com.adopt.OCS.ratingengine.repos.ErrorRatedRecordRepository;
import com.adopt.OCS.ratingengine.repos.RatedRecordRepository;
import com.adopt.OCS.ratingengine.utils.*;
import com.adopt.OCS.repository.CustPlanMappingRepository;
import com.adopt.OCS.repository.PostpaidPlanRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
@Slf4j
public class RatingEngineService {

    @Autowired
    private AAARecordRepository aaaRecordRepository;

    @Autowired
    private RatedRecordRepository ratedRecordRepository;

    @Autowired
    private RatePackageRegistry ratePackageRegistry;

    @Autowired
    private RatePackageGroupMappingRegistry ratePackageGroupMappingRegistry;

    @Autowired
    private CustPlanMappingRepository custPlanMapppingRepository;

    @Autowired
    private PostpaidPlanRepository postpaidPlanRepo;

    @Autowired
    private PushRecordToKafka pushRecordToKafka;

    @Autowired
    private ErrorRatedRecordRepository errorRatedRecordRepository;
    
    @Autowired
    private EntityMapper entityMapper;

    /**
     * Process an AAA record message from Kafka
     */
    @Transactional(isolation = Isolation.READ_COMMITTED)
    public void processAAARecord(AAARecordMessage message) {
        try {
//            ratePackageRegistry.addValuesToRegistry();
//            ratePackageGroupMappingRegistry.addValuesToRegistry();
            log.info("Processing AAA record for customer: {}, session: {}",
                    message.getCustomerId(), message.getSessionId());

            // Validate message
            if (!message.isValid()) {
                log.error("Invalid AAA message: {}", message.getValidationErrorMessage());
                return;
            }

            // Calculate data usage if not provided
            message.calculateDataUsage();
//            message.calculateSessionDuration();

            // Check if already processed
//            if (aaaRecordRepository.existsBySessionId(message.getSessionId())) {
//                log.warn("AAA record with session ID {} already exists, skipping", message.getSessionId());
//                return;
//            }

            // Save raw AAA record
            AAARecord aaaRecord = EntityMapper.convertAAARecordMessageToAAARecord(message);
            aaaRecord = aaaRecordRepository.save(aaaRecord);
            log.info("Saved raw AAA record with ID: {}", aaaRecord.getAaaRecordId());

            // Rate the AAA record
            RatedRecord ratedRecord = rateAAARecord(aaaRecord);
            if (ratedRecord != null) {
                ratedRecordRepository.save(ratedRecord);
                log.info("Successfully rated AAA record with ID: {}, final amount: {}",
                        ratedRecord.getRatedRecordId(), ratedRecord.getTotalCharge());
                pushRecordToKafka.pushRecordToActiveTopics(ratedRecord);
            } else {
                log.error("Failed to rate AAA record with ID: {}", aaaRecord.getAaaRecordId());
                aaaRecord.setProcessingStatus(RatingConstants.ERROR);
                aaaRecord.setErrorMessage("Rating failed");
                aaaRecordRepository.save(aaaRecord);
            }

        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error processing AAA record: {}", e.getMessage(), e);
        }
    }

    /**
     * Rate an AAA record based on rate packages and customer plan
     */
    private RatedRecord rateAAARecord(AAARecord aaaRecord) {
        try {
            log.info("Rating AAA record for customer: {}, data usage: {} GB",
                    aaaRecord.getCustomerId(), aaaRecord.getTotalDataUsageGB());

            // Get customer plan mapping
            CustPlanMappping planMapping = custPlanMapppingRepository.findByCprId(Long.valueOf(aaaRecord.getCprId()));
            if (planMapping == null) {
                log.error("No plan mapping found for customer ID: {}", aaaRecord.getCustomerId());
                entityMapper.createErrorRatedRecord(aaaRecord, CheckpointConstants.PLAN_MAPPING_MISSING.name(), "No plan mapping found for customer ID: " + aaaRecord.getCustomerId());
                return null;
            }

            // Get postpaid plan
            Optional<PostpaidPlan> planOpt = postpaidPlanRepo.findById(planMapping.getPlanId());
            if (!planOpt.isPresent()) {
                log.error("Postpaid plan not found for plan ID: {}", planMapping.getPlanId());
                entityMapper.createErrorRatedRecord(aaaRecord, CheckpointConstants.POSTPAID_PLAN_NOT_FOUND.name(), "Postpaid plan not found for plan ID: " + planMapping.getPlanId());
                return null;
            }

            PostpaidPlan postpaidPlan = planOpt.get();

            // Get rate package mapping for NAS IP
            CopyOnWriteArrayList<RegexRatePackageMapping> mappings =
                    ratePackageGroupMappingRegistry.getRatePackageMappingsByGroupId(postpaidPlan.getPackageGroupId());

//            ratePackageGroupMappingRegistry.getByMappingGroupId1();

            if (!postpaidPlan.getAllowOverUsage()) {
                log.error("No rate package mapping found for Group ID: {}", postpaidPlan.getPackageGroupId());
                entityMapper.createErrorRatedRecord(aaaRecord, CheckpointConstants.ALLOW_OVER_USAGE_DISABLED.name(), "Allow Over Usage is not set so seting total charge and final Ammount as Zero for NAS IP: " + aaaRecord.getNasIp());
                return null;
            }

            if (mappings == null) {
                log.error("No rate package mapping found for Group ID: {}", postpaidPlan.getPackageGroupId());
                entityMapper.createErrorRatedRecord(aaaRecord, CheckpointConstants.RATE_PACKAGE_MAPPING_NOT_FOUND.name(), "No rate package mapping found for NAS IP: " + aaaRecord.getNasIp());
                return null;
            }

            RatePackage ratePackage = null;
            for (RegexRatePackageMapping mapping : mappings) {
                if (mapping.matches(aaaRecord)) {
                    ratePackage = mapping.getRatePackage();
                    break;
                }
            }

            if (ratePackage == null || ratePackage.getIsDeleted()) {
                log.error("Rate package not found in mapping for NAS IP: {}", aaaRecord.getNasIp());
                entityMapper.createErrorRatedRecord(aaaRecord, CheckpointConstants.RATE_PACKAGE_NOT_AVAILABLE.name(), "Rate package not found in mapping");
                return null;
            }

            // Calculate charges
            RatingResult ratingResult = calculateCharges(aaaRecord, ratePackage, postpaidPlan);
            if (ratingResult == null) {
                log.error("Failed to calculate charges for AAA record ID: {}", aaaRecord.getAaaRecordId());
                entityMapper.createErrorRatedRecord(aaaRecord, CheckpointConstants.CONFIGURATION_CHECK_ERROR.name(), "Failed to calculate charges");
                return null;
            }

            // Create rated record
            RatedRecord ratedRecord = EntityMapper.createRateRecord(aaaRecord, postpaidPlan, ratePackage, ratingResult);
            // Update AAA record status
            aaaRecord.setProcessingStatus(RatingConstants.RATED);
            aaaRecordRepository.save(aaaRecord);

            return ratedRecord;
        } catch (Exception e) {
            log.error("Error rating AAA record: {}", e.getMessage(), e);
            e.printStackTrace();
            entityMapper.createErrorRatedRecord(aaaRecord, CheckpointConstants.CONFIGURATION_CHECK_ERROR.name(), "Rating error: " + e.getMessage());
            return null;
        }
    }

    /**
     * Calculate charges based on rate package, postpaid plan and usage
     */

    public RatingResult calculateCharges(AbstractRate record, RatePackage ratePackage, PostpaidPlan postpaidPlan) {
        try {
            String acctInputGigawords = record.getAcctInputGigawords();
            String acctOutputGigawords = record.getAcctOutputGigawords();
            BigDecimal totalDataUsageBytes = record.getTotalDataUsageBytes();

            BigDecimal additionalUsage = BigDecimal.ZERO;

            if (acctInputGigawords != null && !acctInputGigawords.isEmpty()) {
                BigDecimal inputUsage = UnitConverter.convertToRateUnit(
                        new BigDecimal(acctInputGigawords),
                        RatingConstants.GB,
                        RatingConstants.BYTES
                ).multiply(BigDecimal.valueOf(4));
                additionalUsage = additionalUsage.add(inputUsage);
            }

            if (acctOutputGigawords != null && !acctOutputGigawords.isEmpty()) {
                BigDecimal outputUsage = UnitConverter.convertToRateUnit(
                        new BigDecimal(acctOutputGigawords),
                        RatingConstants.GB,
                        RatingConstants.BYTES
                ).multiply(BigDecimal.valueOf(4));
                additionalUsage = additionalUsage.add(outputUsage);
            }

            if (additionalUsage.compareTo(BigDecimal.ZERO) > 0) {
                totalDataUsageBytes = totalDataUsageBytes.add(additionalUsage);
            }

            // safely assign back
            record.setTotalDataUsageBytes(totalDataUsageBytes);

            BigDecimal ratePerUnit = new BigDecimal(ratePackage.getRatePerPulse());
            
            BigDecimal baseCharge = BigDecimal.ZERO;
            BigDecimal overageCharge = BigDecimal.ZERO;
            BigDecimal totalCharge = BigDecimal.ZERO;

            // Convert usage to rate unit
            if (postpaidPlan.getQuotatype().equalsIgnoreCase(RatingConstants.QUATA_TYPE_DATA)) {
                if (ratePackage.getBaseDataLimit() != null && ratePackage.getBaseDataLimit() > 0) {
                    BigDecimal includedQuotaBytes = UnitConverter.convertToRateUnit(
                            BigDecimal.valueOf(ratePackage.getBaseDataLimit()),
                            ratePackage.getQuotaUnit(),
                            RatingConstants.BYTES
                    );
                    
                    if (totalDataUsageBytes.compareTo(includedQuotaBytes) <= 0) {
                        baseCharge = calculatePulseBasedCharges(ratePackage, totalDataUsageBytes, ratePerUnit);
                    } else {
                        baseCharge = calculatePulseBasedCharges(ratePackage, includedQuotaBytes, ratePerUnit);
                        BigDecimal overageBytes = totalDataUsageBytes.subtract(includedQuotaBytes);
                        
                        BigDecimal overageRate = ratePackage.getOverageRatePerPulse() != null ?
                                new BigDecimal(ratePackage.getOverageRatePerPulse()) : ratePerUnit;
                        overageCharge = calculatePulseBasedCharges(ratePackage, overageBytes, overageRate);
                    }
                } else {
                    baseCharge = calculatePulseBasedCharges(ratePackage, totalDataUsageBytes, ratePerUnit);
                }
                totalCharge = baseCharge.add(overageCharge);
            } else if (postpaidPlan.getQuotatype().equalsIgnoreCase(RatingConstants.QUATA_TYPE_TIME)) {
                // Similar logic can be applied for time-based quota if needed
                totalCharge = calculatePulseBasedCharges(ratePackage, new BigDecimal(record.getAcctSessionTime()), ratePerUnit);
                baseCharge = totalCharge;
            }


            BigDecimal finalAmount = totalCharge;

            RatingResult result = new RatingResult();
            result.setRatePerUnit(ratePerUnit);
            result.setBaseCharge(baseCharge);
            result.setOverageCharge(overageCharge);
            result.setTotalCharge(totalCharge);
            result.setFinalAmount(finalAmount);
            
            if (ratePackage.getBaseDataLimit() != null) {
                BigDecimal includedQuotaBytes = UnitConverter.convertToRateUnit(
                            BigDecimal.valueOf(ratePackage.getBaseDataLimit()),
                            ratePackage.getQuotaUnit(),
                            RatingConstants.BYTES
                    );
                result.setIncludedQuotaGB(UnitConverter.convertToRateUnit(includedQuotaBytes, RatingConstants.BYTES, RatingConstants.GB));
                result.setIncludedQuotaMB(UnitConverter.convertToRateUnit(includedQuotaBytes, RatingConstants.BYTES, RatingConstants.MB));
            } else {
                result.setIncludedQuotaGB(BigDecimal.ZERO);
                result.setIncludedQuotaMB(BigDecimal.ZERO);
            }
            
            if(postpaidPlan.getQuotatype().equalsIgnoreCase(RatingConstants.QUATA_TYPE_DATA)){
                result.setOverageUsageGB(UnitConverter.convertToRateUnit(totalDataUsageBytes,RatingConstants.BYTES,RatingConstants.GB));
                result.setOverageUsageMB(UnitConverter.convertToRateUnit(totalDataUsageBytes,RatingConstants.BYTES,RatingConstants.MB));
            }else if(postpaidPlan.getQuotatype().equalsIgnoreCase(RatingConstants.QUATA_TYPE_TIME)){
                result.setOverageUsageTimeInSeconds(record.getAcctSessionTime());
            }

            result.setUsagePercentage(BigDecimal.valueOf(100)); // 100% usage

            return result;

        } catch (Exception e) {
            e.printStackTrace();
            log.error("Error calculating charges: {}", e.getMessage(), e);
            return null;
        }
    }

    public static BigDecimal calculatePulseBasedCharges(RatePackage ratePackage, BigDecimal usedQuota, BigDecimal pulseRate) {

        // Find the matching pulse for the given rateUnit
        PulseManagement pulse = ratePackage.getPulse();
        Long pulseSize = pulse.getPulseValue().longValue(); // e.g., size in MB

        BigDecimal totalUsage = null;
        Long consumedPulses = null;
        Long extconsumedPulses = ratePackage.getConsumedPulses() != null && !ratePackage.getConsumedPulses().isEmpty() ? Long.parseLong(ratePackage.getConsumedPulses()) : 0L;
        if(ratePackage.getServiceType().equalsIgnoreCase(RatingConstants.QUATA_TYPE_DATA)){
            totalUsage = UnitConverter.convertBytesToUnit(usedQuota, pulse.getPulseUnit());
            consumedPulses = UnitConverter.calculatePulses(totalUsage.longValue(), pulseSize, ratePackage.getRoundingMode());
            ratePackage.setConsumedPulses(String.valueOf(extconsumedPulses + consumedPulses));
        }else if(ratePackage.getServiceType().equalsIgnoreCase(RatingConstants.QUATA_TYPE_TIME)){
            totalUsage = UnitConverter.convertSecondsToTimeUnit(usedQuota, pulse.getPulseUnit());
            consumedPulses = UnitConverter.calculateTimePulses(totalUsage, BigDecimal.valueOf(pulseSize), ratePackage.getRoundingMode());
            ratePackage.setConsumedPulses(String.valueOf(extconsumedPulses + consumedPulses));
        }

        return BigDecimal.valueOf(consumedPulses).multiply(pulseRate);
    }
} 
