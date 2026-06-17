package com.adopt.OCS.services;

import java.util.List;

import javax.naming.NamingException;

import com.adopt.OCS.aaa.data.CustomerData;
import com.adopt.OCS.entity.DeviceDriver;
import com.adopt.OCS.helper.DeviceDriverDTO;

public interface DeviceDriverService
{
	List<DeviceDriver> findAll(Integer mvnoId);
	DeviceDriver findById(Long id, Integer mvnoId);
	DeviceDriver add(DeviceDriverDTO deviceDriverDto, Integer mvnoId);
	DeviceDriver update(DeviceDriverDTO deviceDriverDto, Integer mvnoId);
	void delete(Long deviceDriverId, Integer mvnoId);

	Boolean authUser(String username , String password , String address);

	Boolean verifyAuthUser(String name,Integer mvnoId);

	List<DeviceDriver> getDeviceDriverByName(String deviceDriverName , Integer mvnoId);


	Boolean validateByName(String name , Integer mvnoId);

	CustomerData isUserExist(String configurationName , String username , String password , Integer mvnoId) throws NamingException;


}
