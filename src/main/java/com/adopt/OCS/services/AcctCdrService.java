package com.adopt.OCS.services;


import com.adopt.OCS.dto.CDRSearchDTO;
import com.adopt.OCS.helper.AcctCdrSearchDTO;
import com.adopt.OCS.helper.AcctShowDTO;
import org.springframework.data.domain.Page;

import com.adopt.OCS.dto.PaginationDTO;
import com.adopt.OCS.entity.AcctCdr;

import javax.servlet.http.HttpServletRequest;

public interface AcctCdrService {

	Page<AcctCdr> findAllAcctCdr(Integer mvnoId, PaginationDTO paginationDTO, HttpServletRequest request);
	void deleteAcctCdrById(Long id, Integer mvnoId);
	Page<AcctCdr> findAcctCrdUsingFilter(CDRSearchDTO paginationDTO, Integer mvnoId);
	AcctCdr findAcctCdrById(Long cdrId, Integer mvnoId);

   Page<AcctShowDTO> findAcctCdrByRequest(AcctCdrSearchDTO acctCdrSearchDTO , Integer mvnoId);
}
