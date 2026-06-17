package com.adopt.OCS.repository;

import com.adopt.OCS.entity.DeviceDriver;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface DeviceDriverRepository extends JpaRepository<DeviceDriver , Long> , QuerydslPredicateExecutor<DeviceDriver> {
}
