package com.adopt.OCS.ratingengine.repos;

import com.adopt.OCS.ratingengine.model.RatePackageGroupMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import javax.transaction.Transactional;
import java.util.List;

@Repository
public interface RatePackageGroupMappingRepo extends JpaRepository<RatePackageGroupMapping, Long> {

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM tblt_rate_package_group_mapping WHERE group_id = :groupId", nativeQuery = true)
    void deleteMappingsByGroupId(Long groupId);

    List<RatePackageGroupMapping> findByGroupId(Long groupId);


    int deleteAllByGroupId(Long groupId);
}
