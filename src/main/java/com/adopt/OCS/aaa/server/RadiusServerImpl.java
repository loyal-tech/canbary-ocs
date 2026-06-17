//package com.adopt.OCS.aaa.server;
//
//import java.net.InetSocketAddress;
//import java.util.List;
//
//import org.slf4j.Logger;import org.slf4j.LoggerFactory;
//
//import com.adopt.OCS.aaa.constant.AAAConstant;
//import com.adopt.OCS.aaa.data.CustomerData;
//import com.adopt.OCS.aaa.packet.AccessRequest;
//import com.adopt.OCS.aaa.packet.AccountingRequest;
//import com.adopt.OCS.aaa.packet.RadiusPacket;
//import com.adopt.OCS.aaa.snmp.SNMPCounters;
//import com.adopt.OCS.aaa.util.RadiusServer;
//import com.adopt.OCS.entity.Client;
//import com.adopt.OCS.entity.CoaDMProfile;
//import com.adopt.OCS.utils.CommonConstants;
//import com.adopt.OCS.utils.RadiusUtils;
//
//
//public class RadiusServerImpl extends RadiusServer {
//
//	private static final String REPLY_MESSAGE = "Reply-Message";
//	private static final Logger log = LoggerFactory.getLogger(RadiusServerImpl.class);
////	AuthAcctUtilityImpl authAcctUtilityImpl=new AuthAcctUtilityImpl();
//	AuthServiceImpl authServiceImpl=new AuthServiceImpl();
////	AcctServiceImpl acctServiceImpl=new AcctServiceImpl();
//	AcctingServiceImpl acctingService=new AcctingServiceImpl();
//	DynaAuthServiceImpl dynaAuthServiceImpl=new DynaAuthServiceImpl();
//
//	private String authenticationMode;
//
//	@Override
//	public String getSharedSecret(InetSocketAddress client) {
//		RadiusUtility radUtil=new RadiusUtility();
//		try {
//			log.debug("In Method getSharedSecret");
//			Client cltData=radUtil.identifyClientOnly(client.getAddress().toString().substring(1),null);
//			if (log.isDebugEnabled()) {
//				log.debug(String.format("Recevied Request From : %s Key is %s and mvno is %s",client.getAddress().toString().substring(1),cltData.getSharedKey(),cltData.getMvnoId()));
//			}
//			return cltData.getSharedKey();
//		} catch(Exception e) {
//			log.error("Error while getSharedSecret"+e.getMessage());
//			e.printStackTrace();
//		}
//		return null;
//	}
//
//	@Override
//	public String getUserPassword(String userName) {
//		if (log.isDebugEnabled()) {
//			log.debug(String.format("UserPassword %s",userName));
//		}
//		return "DUMMY";
//	}
//
//	@Override
//	public RadiusPacket dynaAuthRequestReceived(RadiusPacket dynaAuthRequest, InetSocketAddress client) {
//		RadiusPacket dynaResponse = null;
//		try {
//			dynaResponse=dynaAuthServiceImpl.dynaAuthRequestReceived(dynaAuthRequest, client);
//		} catch(Exception e) {
//			log.error("Error while performing operation",e);
//		}
//		return dynaResponse;
//	}
//
//	/**
//	 * Method for Auth Response
//	 * @param request Radius request packet
//	 * @param client address of Radius client
//	 * @return
//	 */
//	@Override
//	public RadiusPacket accessRequestReceived(AccessRequest request,InetSocketAddress client) {
//		RadiusPacket accessResponse=new RadiusPacket(AAAConstant.ACCESS_REJECT,request.getPacketIdentifier());
//		try {
//			accessResponse=authServiceImpl.accessRequestReceived(request, client);
//		} catch(Exception e) {
//			accessResponse.addAttribute(REPLY_MESSAGE,"Internal Error Authentication Fail");
//			accessResponse.setPacketType(AAAConstant.ACCESS_REJECT);
//			log.error("Error while performing operation",e);
//		}
//		return accessResponse;
//	}
//
//
//	private void snmpCounterForAcctRequest(String acctStatusType) {
//		SNMPCounters snmpCounters=new SNMPCounters();
//		if(acctStatusType != null) {
//			if(acctStatusType.equalsIgnoreCase("Start")) {
//				snmpCounters.incrementAcctStart();
//			} else if(acctStatusType.equalsIgnoreCase("Stop")) {
//				snmpCounters.incrementAcctStop();
//			} else if(acctStatusType.equalsIgnoreCase("Interim-Update")) {
//				snmpCounters.incrementAcctUpdate();
//			} else if(acctStatusType.equalsIgnoreCase("Proxy-Start")) {
//				snmpCounters.incrementProxyAcctStart();
//			} else if(acctStatusType.equalsIgnoreCase("Proxy-Stop")) {
//				snmpCounters.incrementProxyAcctStop();
//			} else if(acctStatusType.equalsIgnoreCase("Proxy-Interim-Update")) {
//				snmpCounters.incrementProxyAcctUpdate();
//			}
//		}
//	}
//
//
//	/**
//	 * Method for Accounting start and stop Response
//	 * @param request Radius request packet
//	 * @param client address of Radius client
//	 * @return
//	 */
//	@Override
//	public RadiusPacket accountingRequestReceived(AccountingRequest request, InetSocketAddress client) {
//		RadiusPacket accoutningResponse=new RadiusPacket(AAAConstant.ACCOUNTING_RESPONSE,request.getPacketIdentifier());
//		String authenticationType = RadiusUtils.readValueFromProperties("radius.authentication.type");
//		if(authenticationType == null) {
//			authenticationType = CommonConstants.AUTHENTICATION_TYPE_DEPENDENT;
//		}
//		SNMPCounters snmpCounters=new SNMPCounters();
//		try{
//			accoutningResponse=acctingService.accountingRequestReceived(request, client);
//		} catch(Exception e) {
//			log.error("Error while processing accounting request",e);
//			e.printStackTrace();
//			snmpCounters.incrementAcctFail();
//		}
//		return accoutningResponse;
//	}
//
//	private void intiateCoAAcct(boolean firecoa,Long DMProfileId,Long CoAProfileId,boolean expiry,CustomerData custRetrunData,List<CoaDMProfile> coaDMProfileDataList,
//								String strDMCoAIP,String strUsername,AccountingRequest request) {
//		try {
//			log.debug("In method intiateCoAAcct:"+firecoa);
//			RadiusUtility radiusUtility=new RadiusUtility();
//			if(firecoa && (DMProfileId!=0L || CoAProfileId!=0L) && (custRetrunData.getStatus().equals(CommonConstants.PLAN_INACTIVE) || !custRetrunData.getCustomerBasePlan().get(0).isUsagereached())) {
//				log.debug("CoA/DM True and Client Group Found");
//				CoaDMProfile coaProfileData=null;
//				try {
//					log.debug("CoA Profile Cache size:"+coaDMProfileDataList.size());
//					if(custRetrunData.getCustomerBasePlan().get(0).isAllowoverusage() || (custRetrunData.getStatus().equals(CommonConstants.PLAN_INACTIVE) ||  custRetrunData.getCustomerBasePlan().get(0).isPlanQosFire())) {
//						if(coaProfileData==null && CoAProfileId!=0L) {
//							if (coaDMProfileDataList!=null && coaDMProfileDataList.size()>0) {
//								for (int i = 0; i < coaDMProfileDataList.size(); i++) {
//									if(CoAProfileId==coaDMProfileDataList.get(i).getCoaDMProfileId()) {
//										coaProfileData=coaDMProfileDataList.get(i);
//										coaProfileData.setGateway(strDMCoAIP);
//									}
//								}
//							}
//						} else if(coaProfileData==null && DMProfileId!=0L) {
//							if (coaDMProfileDataList!=null && coaDMProfileDataList.size()>0) {
//								for (int i = 0; i < coaDMProfileDataList.size(); i++) {
//									if(DMProfileId==coaDMProfileDataList.get(i).getCoaDMProfileId()) {
//										coaProfileData=coaDMProfileDataList.get(i);
//										coaProfileData.setGateway(strDMCoAIP);
//									}
//								}
//							}
//						}
//					}else {
//						if(coaProfileData==null && DMProfileId!=0L) {
//							if (coaDMProfileDataList!=null && coaDMProfileDataList.size()>0) {
//								for (int i = 0; i < coaDMProfileDataList.size(); i++) {
//									if(DMProfileId==coaDMProfileDataList.get(i).getCoaDMProfileId()) {
//										coaProfileData=coaDMProfileDataList.get(i);
//										coaProfileData.setGateway(strDMCoAIP);
//									}
//								}
//							}
//						}
//					}
//
//					if(!expiry) {
//						if((coaProfileData==null || (custRetrunData.getStatus().equals(CommonConstants.PLAN_INACTIVE) || custRetrunData.getCustomerBasePlan().get(0).isAllowoverusage())) && CoAProfileId!=0L) {
//							if (coaDMProfileDataList!=null && coaDMProfileDataList.size()>0) {
//								for (int i = 0; i < coaDMProfileDataList.size(); i++) {
//									if(CoAProfileId==coaDMProfileDataList.get(i).getCoaDMProfileId()) {
//										coaProfileData=coaDMProfileDataList.get(i);
//										coaProfileData.setGateway(strDMCoAIP);
//									}
//								}
//							}
//						}
//					}
//					log.debug("coaProfileData:"+coaProfileData+":Expiry:"+expiry);
//
//
//					if(coaProfileData!=null) {
//						log.debug("DM Profile Found : "+coaProfileData.getName());
//						log.debug("CoA/DM Firing on:"+coaProfileData.getGateway()+":Key:"+coaProfileData.getSharedkey()+":Port:"+coaProfileData.getPort());
//						radiusUtility.initiateCoADM(coaProfileData,request,strUsername,custRetrunData);
//					} else {
//						log.debug("CoA/DM Profile Not Found Skipping CoA/DM");
//					}
//				} catch(Exception e) {
//					log.debug("CoA/DM Failed:"+e.getMessage());
//				}
//			} else {
//				log.debug("CoA/DM NOT Required Username:"+strUsername+"Overusage Flag:"+custRetrunData.getCustomerBasePlan().get(0).isUsagereached());
//			}
//		} catch(Exception e) {
//			e.printStackTrace();
//		}
//	}
//
//}
