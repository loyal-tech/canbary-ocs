package com.adopt.OCS.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.adopt.OCS.entity.DBMapping;
import com.adopt.OCS.entity.RadiusProfile;
import com.adopt.OCS.services.CacheConfigService;
//import com.adopt.OCS.services.impl.TestCacheMechanism;
import com.adopt.OCS.utils.RadiusConstants;

@RestController
@RequestMapping("/AdoptOcsEngine")
@CrossOrigin(origins = "*")
public class CacheConfigController 
{
	@Autowired
	APIResponseController apiResponseController;
	@Autowired
	CacheConfigService cacheConfigService;
//	@Autowired
//	TestCacheMechanism testCacheMechanism;
	
	@GetMapping("/configServer")
    public ResponseEntity<Map<String, Object>> findAllConfigServerData()
    {
		Map<String, Object> response = new HashMap<>();
		try 
		{
			response = cacheConfigService.cacheServerConfig();
			return apiResponseController.apiResponse(RadiusConstants.SUCCESS, response);
		} 
		catch (Exception e) 
		{
		    response.put(RadiusConstants.ERROR_MESSAGE, e.getMessage());
		    return apiResponseController.apiResponse(RadiusConstants.FAIL, response);
		}
    }
    
//    @GetMapping("/radiusProfile")
//    public ResponseEntity<Map<String, Object>> findAllRadiusProfileData()
//    {
//		Map<String, Object> response = new HashMap<>();
//		try
//		{
//			List<RadiusProfile> cacheAuthProfileData = cacheConfigService.cacheAuthProfileData();
//			response.put("radiusProfileList", cacheAuthProfileData);
//			return apiResponseController.apiResponse(RadiusConstants.SUCCESS, response);
//		}
//		catch (Exception e)
//		{
//		    response.put(RadiusConstants.ERROR_MESSAGE, e.getMessage());
//		    return apiResponseController.apiResponse(RadiusConstants.FAIL, response);
//		}
//    }

//    @GetMapping("/radiusProfileAgain")
//    public ResponseEntity<Map<String, Object>> findAllRadiusProfileDataAgain()
//    {
//		Map<String, Object> response = new HashMap<>();
//		try
//		{
//			List<RadiusProfile> radiusProfileData = testCacheMechanism.findRadiusProfileCache();
//			response.put("radiusProfileList", radiusProfileData);
//			return apiResponseController.apiResponse(RadiusConstants.SUCCESS, response);
//		}
//		catch (Exception e)
//		{
//		    response.put(RadiusConstants.ERROR_MESSAGE, e.getMessage());
//		    return apiResponseController.apiResponse(RadiusConstants.FAIL, response);
//		}
//    }
    
    @GetMapping("/dbMapping")
    public ResponseEntity<Map<String, Object>> findAllDbMappingData()
    {
		Map<String, Object> response = new HashMap<>();
		try 
		{
			List<DBMapping> cacheDbMappingData = cacheConfigService.cacheDbMappingData();
			response.put("dbMappingList", cacheDbMappingData);
			return apiResponseController.apiResponse(RadiusConstants.SUCCESS, response);
		} 
		catch (Exception e) 
		{
		    response.put(RadiusConstants.ERROR_MESSAGE, e.getMessage());
		    return apiResponseController.apiResponse(RadiusConstants.FAIL, response);
		}
    }

	@GetMapping("/reloadCache")
	public ResponseEntity<Map<String, Object>> reloadCache()
	{
		Map<String, Object> response = new HashMap<>();
		try
		{
			cacheConfigService.reloadCache();;
			return apiResponseController.apiResponse(RadiusConstants.SUCCESS, response);
		}
		catch (Exception e)
		{
			response.put(RadiusConstants.ERROR_MESSAGE, e.getMessage());
			return apiResponseController.apiResponse(RadiusConstants.FAIL, response);
		}
	}
}
