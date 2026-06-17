package com.adopt.OCS.ippool.service;

import com.adopt.OCS.dto.PageableResponse;
import com.adopt.OCS.dto.PaginationDTO;
import com.adopt.OCS.ippool.domain.IPPoolAllocationDtls;
import com.adopt.OCS.ippool.model.IPPoolAllocationDtlsDTO;

import java.util.List;

public interface IPPoolAllocationService {
    IPPoolAllocationDtls findByPoolId(Long poolId, Long mvnoId);
    PageableResponse<IPPoolAllocationDtlsDTO> getListByPageAndSize(PaginationDTO paginationDTO, Long poolId) ;
    List<IPPoolAllocationDtls> findAll(Long mvnoId);

    IPPoolAllocationDtls findByIPAndPoolId(Long poolId, String ipAddress);
}
