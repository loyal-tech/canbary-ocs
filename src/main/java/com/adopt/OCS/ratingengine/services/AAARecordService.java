package com.adopt.OCS.ratingengine.services;

import com.adopt.OCS.ratingengine.model.AAARecord;
import com.adopt.OCS.ratingengine.repos.AAARecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Sort;

import java.util.Optional;

@Service
public class AAARecordService {

    @Autowired
    private AAARecordRepository aaaRecordRepository;

    public Page<AAARecord> getAllAAARecordsPaginated(int page, int pageSize) {
        Pageable pageable = PageRequest.of(page, pageSize, Sort.by("aaaRecordId").descending());
        return aaaRecordRepository.findAll(pageable);
    }
    
    public Optional<AAARecord> getAAARecordById(Long id) {
        return aaaRecordRepository.findById(id);
    }
}