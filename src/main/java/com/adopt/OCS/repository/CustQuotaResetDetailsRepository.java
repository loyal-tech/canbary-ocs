package com.adopt.OCS.repository;

import com.adopt.OCS.entity.CustQuotaResetDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustQuotaResetDetailsRepository extends JpaRepository<CustQuotaResetDetails, Integer> {
}
