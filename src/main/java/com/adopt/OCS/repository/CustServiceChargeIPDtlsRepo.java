package com.adopt.OCS.repository;

import com.adopt.OCS.entity.CustServiceChargeIPDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustServiceChargeIPDtlsRepo extends JpaRepository<CustServiceChargeIPDetails, Integer> {
    CustServiceChargeIPDetails findByStaticIPAdrress(String staticIPAdrress);
}

