package com.adopt.OCS.ratingengine.repos;


import com.adopt.OCS.ratingengine.model.RatePackageGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RatePackageGroupRepo extends JpaRepository<RatePackageGroup, Long> {

}
