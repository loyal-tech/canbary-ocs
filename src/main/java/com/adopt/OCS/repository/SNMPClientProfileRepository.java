package com.adopt.OCS.repository;

import com.adopt.OCS.entity.SNMPClientProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface SNMPClientProfileRepository extends JpaRepository<SNMPClientProfile,Long>, QuerydslPredicateExecutor {
}
