package com.adopt.OCS.repository;

import com.adopt.OCS.entity.VLANManagement;
import com.adopt.OCS.entity.VLANValidationMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface VlanValidationMappingRepository extends JpaRepository<VLANValidationMapping, Long>, QuerydslPredicateExecutor<VLANManagement> {
}
