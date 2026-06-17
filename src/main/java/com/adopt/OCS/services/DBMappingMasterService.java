package com.adopt.OCS.services;

import java.util.List;

import com.adopt.OCS.entity.DBMappingMaster;
import com.adopt.OCS.helper.DBMappingMasterDto;

import javax.servlet.http.HttpServletRequest;

public interface DBMappingMasterService {

	List<DBMappingMaster> findAllDBMappingMasters(Integer mvnoId);

	DBMappingMaster findDBMappingMasterById(Long dbMapingMastersId, Integer mvnoId);

	DBMappingMaster updateDBMappingMaster(DBMappingMaster dBMappingMaster, Integer mvnoId, HttpServletRequest request);

	void deleteDbMappingMasterById(Long dbMapingMastersId, Integer mvnoId);

	DBMappingMaster saveDbMappingMaster(DBMappingMasterDto dBMappingMasterDto, Integer mvnoId);

	List<DBMappingMaster> findDBMappingMastersByName(String name, Integer mvnoId);

	String changeStatus(Long dbMappingMasterId, String status, Integer mvnoId,HttpServletRequest request);

	List<DBMappingMaster> getDBMappingMasters(Integer mvnoId);

}
