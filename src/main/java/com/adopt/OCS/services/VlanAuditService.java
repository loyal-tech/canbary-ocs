package com.adopt.OCS.services;

import com.adopt.OCS.dto.PageableResponse;
import com.adopt.OCS.dto.PaginationDTO;
import com.adopt.OCS.entity.VLANManagement;
import com.adopt.OCS.entity.VlanAudit;
import com.adopt.OCS.utils.PaginationRequestDTO;
import org.springframework.data.domain.Page;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;

public interface VlanAuditService {
    public PageableResponse findVlanAuditList(Integer mvnoId, PaginationDTO paginationDTO);
    public void findVlanAuditList(VLANManagement vlanAudit,String username,String action);
    public void saveVlanAudit(VLANManagement vlanAudit, String username, String action, Integer staffId,String details, String fileName);

    public void saveVlanAuditForUpdate(Map<VLANManagement, String> vlanDifferenceMap, String username, String action, Integer staffId, String fileName);

    public PageableResponse findVlanAuditListByVlanId(Long vlanId, PaginationDTO paginationDTO);

    Page<VlanAudit> filterAudit(Integer mvnoId, PaginationRequestDTO paginationDTO, HttpServletRequest request);
}
