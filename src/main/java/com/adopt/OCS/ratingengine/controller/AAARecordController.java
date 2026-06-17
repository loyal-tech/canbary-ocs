package com.adopt.OCS.ratingengine.controller;

import com.adopt.OCS.ratingengine.model.AAARecord;
import com.adopt.OCS.ratingengine.services.AAARecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("api/v1/ocs"+"/aaa-records")
@CrossOrigin(origins = "*", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS})
public class AAARecordController {

    @Autowired
    private AAARecordService aaaRecordService;

    // Get AAARecord by ID
    @GetMapping("/{id}")
    public ResponseEntity<AAARecord> getById(@PathVariable Long id) {
        Optional<AAARecord> record = aaaRecordService.getAAARecordById(id);
        return record.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Get all AAARecords with pagination
    @PostMapping("/all")
    public ResponseEntity<Page<AAARecord>> getAllPaginated(@RequestBody Map<String, Integer> paginationRequest) {
        int page = paginationRequest.getOrDefault("page", 0);
        int pageSize = paginationRequest.getOrDefault("pageSize", 10);
        
        Page<AAARecord> recordsPage = aaaRecordService.getAllAAARecordsPaginated(page, pageSize);
        return ResponseEntity.ok(recordsPage);
    }

}
