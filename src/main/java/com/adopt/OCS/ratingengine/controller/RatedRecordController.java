package com.adopt.OCS.ratingengine.controller;

import com.adopt.OCS.ratingengine.model.RatedRecord;
import com.adopt.OCS.ratingengine.services.RatedRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("api/v1/ocs"+"/rated-records")
@CrossOrigin(origins = "*")
public class RatedRecordController {

    @Autowired
    private RatedRecordService ratedRecordService;

    // Get RatedRecord by ID
    @GetMapping("/{id}")
    public ResponseEntity<RatedRecord> getById(@PathVariable("id") Long id) {
        Optional<RatedRecord> record = ratedRecordService.getRatedRecordById(id);
        return record.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Get all RatedRecords with pagination
    @PostMapping("/all")
    public ResponseEntity<Page<RatedRecord>> getAllPaginated(@RequestBody Map<String, Integer> paginationRequest) {
        int page = paginationRequest.getOrDefault("page", 0);
        int pageSize = paginationRequest.getOrDefault("pageSize", 10);

        Page<RatedRecord> recordsPage = ratedRecordService.getAllRatedRecordsPaginated(page, pageSize);
        return ResponseEntity.ok(recordsPage);
    }


    // Delete by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        try {
            ratedRecordService.deleteRatedRecord(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Get filtered column names
    @GetMapping("/columns")
    public List<String> getFilteredColumnNames() {
        return ratedRecordService.getColumnNames();
    }
}
