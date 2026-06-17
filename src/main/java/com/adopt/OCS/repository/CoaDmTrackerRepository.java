package com.adopt.OCS.repository;

import com.adopt.OCS.aaa.data.CoaDmTracker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CoaDmTrackerRepository extends JpaRepository<CoaDmTracker, Long> {

    boolean existsByCauseAndCustpackageid(String cause, Integer cprId);
    boolean existsByCauseAndCustpackageidAndTimeBasePolicyId(String cause, Integer cprId, String timeBasePolicyId);

    boolean existsByCauseAndCustpackageidAndStrAcctSessionId(String cause, Integer cprId, String strAcctSessionId);

    boolean existsByCauseAndCustpackageidAndTimeBasePolicyIdAndStrAcctSessionId(String cause, Integer cprId, String timeBasePolicyId, String strAcctSessionId);
}
