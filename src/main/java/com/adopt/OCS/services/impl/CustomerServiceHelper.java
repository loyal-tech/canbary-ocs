package com.adopt.OCS.services.impl;

import com.adopt.OCS.entity.CustPlanMappping;
import com.adopt.OCS.entity.Customers;
import com.adopt.OCS.repository.CustPlanMappingRepository;
import com.adopt.OCS.repository.CustomersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CustomerServiceHelper {

    @Autowired
    private CustPlanMappingRepository custPlanMappingRepository;

    @Autowired
    private CustomersRepository customersRepository;

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public CustPlanMappping saveCustPlanMappingForceFully(CustPlanMappping custPlanMappping) {
        return custPlanMappingRepository.save(custPlanMappping);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public Customers saveCustomer(Customers customers) {
        return customersRepository.save(customers);
    }
}
