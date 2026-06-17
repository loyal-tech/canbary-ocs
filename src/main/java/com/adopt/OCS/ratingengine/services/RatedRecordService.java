package com.adopt.OCS.ratingengine.services;

import com.adopt.OCS.kafka.KafkaMessageData;
import com.adopt.OCS.kafka.KafkaMessageSender;
import com.adopt.OCS.ratingengine.dto.CustomerRatedRecordSummary;
import com.adopt.OCS.ratingengine.model.RatedRecord;
import com.adopt.OCS.ratingengine.repos.RatedRecordRepository;
import com.adopt.OCS.schedulers.RatedBillScheduler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

import java.lang.reflect.Field;
import java.util.List;
import java.util.stream.Collectors;
import javax.persistence.Column;

@Service
public class RatedRecordService {

    private static final Logger logger = LoggerFactory.getLogger(RatedRecordService.class);
    @Autowired
    private RatedRecordRepository ratedRecordRepository;

    @Autowired
    KafkaMessageSender kafkaMessageSender;

    public static final List<String> commonColumnNames = new ArrayList<>();

    static {
        commonColumnNames.add("rated_by");
        commonColumnNames.add("created_date");
        commonColumnNames.add("modified_date");
        commonColumnNames.add("overage_usage_time_seconds");

        commonColumnNames.add("rating_error_message");
        commonColumnNames.add("usage_percentage");
        commonColumnNames.add("overage_usage_gb");
        commonColumnNames.add("overage_usage_mb");

        commonColumnNames.add("included_quota_gb");
        commonColumnNames.add("included_quota_mb");
        commonColumnNames.add("final_amount");
        commonColumnNames.add("tax_amount");

        commonColumnNames.add("base_charge");
        commonColumnNames.add("overage_charge");
        commonColumnNames.add("total_charge");
        commonColumnNames.add("rate_per_unit");

        commonColumnNames.add("rate_package_group_id");
        commonColumnNames.add("rate_package_id");
        commonColumnNames.add("postpaid_plan_id");
        commonColumnNames.add("session_duration_seconds");

        commonColumnNames.add("total_data_usage_mb");
        commonColumnNames.add("total_data_usage_gb");
        commonColumnNames.add("session_start_time");
        commonColumnNames.add("session_end_time");
        commonColumnNames.add("total_data_usage_bytes");
    }

    public Optional<RatedRecord> getRatedRecordById(Long id) {
        return ratedRecordRepository.findById(id);
    }

    public Page<RatedRecord> getAllRatedRecordsPaginated(int page, int pageSize) {
        Pageable pageable = PageRequest.of(page, pageSize);
        return ratedRecordRepository.findAll(pageable);
    }

//    public List<RatedRecord> getAllRatedRecords() {
//        return ratedRecordRepository.findAll();
//    }

    public void deleteRatedRecord(Long id) {
        if (!ratedRecordRepository.existsById(id)) {
            throw new RuntimeException("RatedRecord not found with id: " + id);
        }
        ratedRecordRepository.deleteById(id);
    }


    public List<String> getColumnNames() {
        List<String> columnNames = new ArrayList<>();

        for (Field field : RatedRecord.class.getDeclaredFields()) {
            Column column = field.getAnnotation(Column.class);
            if (column != null && !column.name().isEmpty()) {
                columnNames.add(column.name());
            }
        }

        columnNames.removeAll(commonColumnNames);

        return columnNames;
    }

    public void generateRatedRecordsBill() {
        List<RatedRecord> ratedRecords = ratedRecordRepository.findByIsBilledFalse();
        logger.info("Found total not billed rated records :::: {}", ratedRecords.size());
        ratedRecords.stream().collect(Collectors.groupingBy(RatedRecord::getCustomerId)).values().forEach(records -> {

            Integer customerId = records.get(0).getCustomerId();
            String username = records.get(0).getUsername();

            BigDecimal totalCharge = records.stream().map(RatedRecord::getTotalCharge).filter(Objects::nonNull).reduce(BigDecimal.ZERO, BigDecimal::add);

            LocalDateTime startDate = records.stream()
                    .map(RatedRecord::getRatingDate)
                    .filter(Objects::nonNull)
                    .min(LocalDateTime::compareTo)
                    .orElse(null);

            LocalDateTime endDate = records.stream()
                    .map(RatedRecord::getRatingDate)
                    .filter(Objects::nonNull)
                    .max(LocalDateTime::compareTo)
                    .orElse(null);

            CustomerRatedRecordSummary summary = new CustomerRatedRecordSummary(customerId, username, totalCharge, records, startDate, endDate);

            logger.info("Sent the rated record summary of custId : {} and Username : {} and totalCharge : {} to kafka for billing", summary.getCustomerId(), summary.getUsername(), summary.getTotalCharge());
            kafkaMessageSender.send(new KafkaMessageData(summary, summary.getClass().getSimpleName()));
            // Mark records as billed
            records.forEach(r -> r.setIsBilled(true));

            // Save to DB
            ratedRecordRepository.saveAll(records);
        });
//        kafkaMessageSender.send(new KafkaMessageData(summaries, summaries.getClass().getSimpleName()));

    }
}