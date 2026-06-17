package com.adopt.OCS.services;

import com.adopt.OCS.entity.RoleScreens;

import java.util.List;

public interface RoleScreenService {
    List<RoleScreens> getScreensByRole(Long id, Integer mvnoId);
    List<RoleScreens> getScreensByRoles(List<Long> ids, Long mvnoId);
}
