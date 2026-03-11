package com.jsp.esop.controller;

import com.jsp.esop.dto.AppResponseDTO;
import com.jsp.esop.dto.GrantDTO;
import com.jsp.esop.entity.GrantEntity;
import com.jsp.esop.service.GrantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigInteger;
import java.util.List;
//new
@RestController
public class GrantController {
    @Autowired
    private GrantService grantService;
    @RequestMapping(value = "/uplodeGrant")
    public AppResponseDTO uplodeGrant(@RequestBody List<GrantDTO> grantDTO){
        return grantService.processUploadGrant(grantDTO);
    }
    @RequestMapping(value = "/getby/{altKey}")
    public @ResponseBody AppResponseDTO getByAltKey(@PathVariable("altKey") BigInteger altKey ){
        return grantService.processFindByAltKey(altKey);

    }
    @RequestMapping(value="/getData")
    public @ResponseBody AppResponseDTO getAll(){

        return grantService.processGetAllRecord();
    }

    @RequestMapping(value = "/getPlanId/{planId}")
    public @ResponseBody AppResponseDTO getPlanId(@PathVariable("planId")  BigInteger planId){
        return grantService.processFindByPlanId(planId);
    }

    @RequestMapping(value = "/getGrantById/{pId}/{gs}/{as}")
    public AppResponseDTO getGrantByPlanIdAndGrantStatusAndAllocationStatus(
            @PathVariable("pId") BigInteger planId,
            @PathVariable("gs") String grantStatus,
            @PathVariable("as") String allocationStatus
    ) {
        return grantService
                .processGetGrantByPlanIdAndGrantStatusAndAllocationStatus(
                        planId, grantStatus, allocationStatus);
    }

    @RequestMapping(value ="/approvedGrants")
    public AppResponseDTO approvedGrant(@RequestBody List<BigInteger> altkeyList){
        return grantService.processApproveGrantStatus(altkeyList);
    }

    @RequestMapping(value ="/acceptedGrant")
    public AppResponseDTO acceptedGrant(@RequestBody List<BigInteger> altkeyList){
        return grantService.processIsAcceptedAltKey(altkeyList);
    }
@RequestMapping("/eligible/{planId}")
    public AppResponseDTO elegibleGrantsByPlantId(@PathVariable("planId") BigInteger planId){
        return grantService.processToGetEligibleGrantsByPlanId(planId);
    }

}

