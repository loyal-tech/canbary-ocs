package com.adopt.OCS.repository;

import com.adopt.OCS.entity.TimeBasePolicyDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TimeBasePolicyDetailsRepository extends JpaRepository<TimeBasePolicyDetails , Long> {
}
