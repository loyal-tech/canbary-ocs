package com.adopt.OCS.ratingengine.repos;

import com.adopt.OCS.ratingengine.model.RatePackage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RatePackageRepo extends JpaRepository<RatePackage, Long> {
}
