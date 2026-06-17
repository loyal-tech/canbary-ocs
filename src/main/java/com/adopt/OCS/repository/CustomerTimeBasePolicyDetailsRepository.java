package com.adopt.OCS.repository;

import com.adopt.OCS.entity.CustomerTimeBasePolicyDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerTimeBasePolicyDetailsRepository extends JpaRepository<CustomerTimeBasePolicyDetails, Long> {

}
