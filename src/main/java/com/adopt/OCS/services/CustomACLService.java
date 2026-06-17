package com.adopt.OCS.services;
/*



import com.adopt.radius.repository.ACLRepositroy;
import com.adopt.radius.utils.ApplicationLogger;
import com.adopt.radius.utils.CommonUtils;
import net.sf.ehcache.Cache;
import net.sf.ehcache.CacheManager;
import net.sf.ehcache.Element;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomACLService {

    private static final Logger logger = LoggerFactory.getLogger(CustomACLService.class);

    @Autowired
    private ACLRepositroy repository;

    private CacheManager cacheManager;

    public CustomACLService() {
        logger.info("Constructor called");
        cacheManager = CacheManager.getInstance();
        //repository = new ACLRepositroy();
        //initCache();
    }

	/*private  Map<String,Map<String,Integer>>  aclMap = null;

	public synchronized Map<String,Map<String,Integer>>  getACLMap(){
		if(aclMap == null){
			aclMap=repository.generateACLMap();
		}
		return aclMap;
	}*/




/*
    @Autowired
    public void initCache() {
        String METHOD = "initCache()";
        Cache aclCache = null;
        Cache domainsCache = null;
        Cache operationsCache = null;
        Cache permissionsCache = null;

        try {
            logger.info(METHOD + " Started");
            aclCache = cacheManager.getCache("aclCache");


            List<Object[]> resultSet = null;

            Object[] resultFields = null;
            List<String> operationList = null;

            Integer role = 0;
            String operation = "";
            Element element = null;
            if (resultSet != null && resultSet.size() > 0) {
                for (int i = 0; i < resultSet.size(); i++) {
                    operationList = null;
                    role = 0;
                    operation = "";

                    resultFields = resultSet.get(i);
                    if(resultFields[0] == null)
                        continue;
                    role = Integer.parseInt(resultFields[0].toString());
                    operation = resultFields[1].toString();

                    logger.info("Role: " + role + " Operation: " + operation);

                    element = aclCache.get(role);
                    if (element != null) {
                        operationList = (List<String>) element.getObjectValue();
                    }
                    if (operationList == null) {
                        operationList = new ArrayList<>();
                    }
                    operationList.add(operation);

                    aclCache.put(new Element(role, operationList));
                }
            }

            //Fetching Domains cache
            domainsCache = cacheManager.getCache("domainsCache");

            element = null;
            resultSet = null;
            resultFields = null;
            String domainName = null;
            resultSet =null;
            Integer classid = -1;

            if (resultSet != null && resultSet.size() > 0) {
                for (int i = 0; i < resultSet.size(); i++) {
                    domainName = null;
                    classid = -1;
                    resultFields = resultSet.get(i);

                    classid = Integer.parseInt(resultFields[0].toString());
                    domainName = resultFields[1].toString();
                    domainsCache.put(new Element(classid, domainName));
                }
            }

            operationsCache = cacheManager.getCache("operationsCache");
            resultSet = null;
            resultFields = null;
            resultSet = null;

            if (resultSet != null && resultSet.size() > 0) {
                for (int i = 0; i < resultSet.size(); i++) {
                    Integer opid = -1;
                    String opname = null;
                    resultFields = resultSet.get(i);

                    opid = Integer.parseInt(resultFields[0].toString());
                    opname = resultFields[1].toString();
                    operationsCache.put(new Element(opid, opname));
                }
            }

            permissionsCache = cacheManager.getCache("permissionsCache");
            resultSet = null;
            resultFields = null;
            resultSet = repository.fetchPermissions();

            if (resultSet != null && resultSet.size() > 0) {
                for (int i = 0; i < resultSet.size(); i++) {
                    operationList = null;
                    Long roleId = 0L;
                    operation = "";

                    resultFields = resultSet.get(i);
                    if(resultFields[0] == null)
                        continue;
                    roleId = Long.valueOf(resultFields[0].toString());
                    operation = resultFields[1].toString();

                    logger.info("Role: " + roleId + " Operation: " + operation);

                    element = permissionsCache.get(roleId);
                    if (element != null) {
                        operationList = (List<String>) element.getObjectValue();
                    }
                    if (operationList == null) {
                        operationList = new ArrayList<>();
                    }
                    operationList.add(operation);

                    permissionsCache.put(new Element(roleId, operationList));
                }
            }

            logger.info(METHOD + " Ended");
        } catch (Exception e) {
            e.printStackTrace();
            if (aclCache != null) {
                aclCache.flush();
                domainsCache.flush();
            }
        }
    }

    public void reloadCache() {

        Cache aclCache = null;
        Cache domainsCache = null;
        Cache operationsCache = null;
        Cache permissionsCache = null;
        try {
            aclCache = cacheManager.getCache("aclCache");
            domainsCache = cacheManager.getCache("domainsCache");
            operationsCache = cacheManager.getCache("operationsCache");
            permissionsCache = cacheManager.getCache("permissionCache");

            aclCache.flush();
            domainsCache.flush();
            operationsCache.flush();
            permissionsCache.flush();

            initCache();
            CommonUtils.resetCachedObjects();
        } catch (Exception e) {

        }
    }
}*/
