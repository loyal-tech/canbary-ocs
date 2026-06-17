package com.adopt.OCS.repository;

import com.adopt.OCS.entity.QOSPolicy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QosPolicyRepository extends JpaRepository<QOSPolicy, Integer> {

    boolean existsById(Long id);

}
