package com.adopt.OCS.repository;

import com.adopt.OCS.entity.TimeBasePolicy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TimeBasePolicyRepository  extends JpaRepository<TimeBasePolicy , Long> {
}
