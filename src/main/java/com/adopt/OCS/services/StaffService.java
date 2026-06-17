package com.adopt.OCS.services;

import java.util.List;
import java.util.Optional;

import com.adopt.OCS.entity.RoleScreens;
import com.adopt.OCS.entity.Staff;

public interface StaffService {

    void saveRoleAndStaff(String queueStaffSuccess, Staff staff, List<RoleScreens> roleScreenList, boolean update,
	    boolean delete,String oldName);

    Optional<Staff> findByUserName(String userName, Long mvnoId);
}
