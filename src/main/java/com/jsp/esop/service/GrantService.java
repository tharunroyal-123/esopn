package com.jsp.esop.service;

import com.jsp.esop.dto.AppResponseDTO;
import com.jsp.esop.dto.GrantDTO;
import com.jsp.esop.entity.GrantEntity;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;

public interface GrantService {
    public AppResponseDTO processUploadGrant(List<GrantDTO> dto);
    public AppResponseDTO processFindByAltKey(BigInteger altKey);
    public AppResponseDTO processGetAllRecord();
    public AppResponseDTO processFindByPlanId(BigInteger planId);
    public AppResponseDTO processGetGrantByPlanIdAndGrantStatusAndAllocationStatus(BigInteger planId,String grantStatus,String allocationStatus);
    public AppResponseDTO processApproveGrantStatus(List<BigInteger> list);
    public AppResponseDTO processIsAcceptedAltKey(List<BigInteger> list);
    public AppResponseDTO processToGetEligibleGrantsByPlanId(BigInteger planId);
}