package com.adopt.OCS.services.impl;

import com.adopt.OCS.entity.ServiceArea;
import com.adopt.OCS.kafka.message.ServiceAreaMessage;
import com.adopt.OCS.repository.ServiceAreaRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServiceAreaImpl {
    @Autowired
    ServiceAreaRepo serviceAreaRepo;

    public ServiceArea saveServiceArea(ServiceAreaMessage message){
        if(message.getCustomerData()!=null){
            ServiceArea serviceArea=new ServiceArea(message);
            ServiceArea serviceArea1=serviceAreaRepo.save(serviceArea);
            return serviceArea1;
        }
        else{
            throw new IllegalArgumentException("No Service Area Found");
        }
    }
}
