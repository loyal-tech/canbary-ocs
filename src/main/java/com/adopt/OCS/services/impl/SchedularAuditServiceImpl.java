package com.adopt.OCS.services.impl;

import com.adopt.OCS.entity.SchedularAudit;
import com.adopt.OCS.repository.SchedularAuditRepository;
import com.adopt.OCS.services.SchedularAuditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SchedularAuditServiceImpl implements SchedularAuditService {

    @Autowired
    private SchedularAuditRepository schedularAuditRepository;

    @Override
    public void saveEntity(SchedularAudit schedularAudit) {
        schedularAuditRepository.save(schedularAudit);
    }
}
