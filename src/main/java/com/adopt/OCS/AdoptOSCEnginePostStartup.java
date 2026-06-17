package com.adopt.OCS;

import com.adopt.OCS.aaa.db.DataSource;
//import com.adopt.OCS.aaa.server.RadiusAAAServer;
import com.adopt.OCS.aaa.snmp.SNMPCounters;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.snmp4j.smi.UdpAddress;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class AdoptOSCEnginePostStartup implements ApplicationRunner {

    @Override
    public void run(ApplicationArguments args) throws Exception {
        final Logger log = LoggerFactory.getLogger(AdoptOSCEnginePostStartup.class);


        SNMPCounters snmpCounters = new SNMPCounters();
        try {
            //init.setPropertiesInNonSpringClass();

            log.warn("***** Adopt OcsEngine Service Starting *****");
            DataSource.setupDataSource();
//            RadiusAAAServer radiusAAAServer = new RadiusAAAServer();
//            radiusAAAServer.startServer();
            log.warn("***** Adopt OcsEngine Service Started *****");

            log.warn("***** Adopt SNMP Starting *****");
            snmpCounters.listen(new UdpAddress("0.0.0.0/1616"));
            log.warn("***** Adopt SNMP Started *****");
        } catch (Exception e) {
            log.error("Error to start AAA Radius: " + e.getMessage());
            e.printStackTrace();
        }
    }

}
