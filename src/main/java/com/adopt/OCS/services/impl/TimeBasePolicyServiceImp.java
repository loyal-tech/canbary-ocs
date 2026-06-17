package com.adopt.OCS.services.impl;

import com.adopt.OCS.entity.TimeBasePolicy;
import com.adopt.OCS.kafka.message.TimeBasePolicyMessage;
import com.adopt.OCS.repository.TimeBasePolicyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TimeBasePolicyServiceImp {

    @Autowired
    private TimeBasePolicyRepository timeBasePolicyRepository;

    public TimeBasePolicy save(TimeBasePolicyMessage message){
        try {
            if (message.getData() != null) {
                TimeBasePolicy timeBasePolicy = new TimeBasePolicy(message);
                TimeBasePolicy timeBasePolicySave = timeBasePolicyRepository.save(timeBasePolicy);
                return timeBasePolicySave;
            } else {
                throw new RuntimeException("INVALID_DATA");
            }
        } catch (RuntimeException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
