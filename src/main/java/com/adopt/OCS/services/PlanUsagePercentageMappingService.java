package com.adopt.OCS.services;

import com.adopt.OCS.entity.PlanUsagePercentageMapping;

import java.util.List;

public interface PlanUsagePercentageMappingService {

    List<PlanUsagePercentageMapping> findPlanUsageMappingByPlanId(Integer planid);

    PlanUsagePercentageMapping getPlanUsageMappinglevelBylevel(Integer planid , Integer level);

}
