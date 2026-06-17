package com.adopt.OCS.services;

import com.adopt.OCS.dto.AccessResponseDto;
import com.adopt.OCS.entity.AccessResponse;
import com.adopt.OCS.utils.PaginationRequestDTO;
import org.springframework.data.domain.Page;

public interface AccessResponseService {

    AccessResponse saveAccessResponse(AccessResponseDto accessResponseDto);

    AccessResponse updateAccessResponse(AccessResponseDto accessResponseDto);

    AccessResponse findAccessResponsebyId(Long id);
    Page<AccessResponse> findAccessResponse(PaginationRequestDTO requestDTO);

    AccessResponse deleteAccessResponsebyId(Long id);


}
