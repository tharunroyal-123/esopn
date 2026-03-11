package com.jsp.esop.service;

import com.jsp.esop.dto.AppResponseDTO;
import com.jsp.esop.dto.GrantDTO;
import com.jsp.esop.entity.GrantEntity;
import com.jsp.esop.repository.GrantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class GrantServiceImpl implements GrantService{




    private GrantRepository grantRepository;

    public GrantServiceImpl(GrantRepository grantRepository)
    {

        this.grantRepository=grantRepository;
    }

    @Override
    public AppResponseDTO processUploadGrant(List<GrantDTO> dtoList) {

        AppResponseDTO appResponseDTO = null;

//        try {
//            List<GrantEntity> entityList = new ArrayList<>();
//
//            for (GrantDTO dto : dtoList) {
//
//                GrantEntity entity = new GrantEntity();
//
//                entity.setAltKey(new BigInteger("1"));
//                entity.setEmpId(dto.getEmpId());
//                entity.setGrantNumber(dto.getGrantNumber());
//                entity.setGrantPrice(dto.getGrantPrice());
//                entity.setFrequency(dto.getFrequency());
//                entity.setPlanId(dto.getPlanId());
//                entity.setCreatedDate(new Date(System.currentTimeMillis()));
//
//                entityList.add(entity);
//            }
//
//            List<GrantEntity> savedEntities = repository.saveAll(entityList);
//
//            appResponseDTO = new AppResponseDTO("200", null, "SUCCESS", savedEntities);
//
//        }
        try{
            List<GrantEntity> grantEntityList=dtoList
                    .stream()
                    .map(GrantEntity::new)
                    .collect(Collectors.toList());
            grantEntityList=grantRepository.saveAll(grantEntityList);
            appResponseDTO = new AppResponseDTO("200", null, "SUCCESS", grantEntityList);
        }
        catch (Exception e) {
            return new AppResponseDTO("500", e.getMessage(), "FAILURE", null);
        }

        return appResponseDTO;
    }

    @Override
    public AppResponseDTO processFindByAltKey(BigInteger altKey) {
        AppResponseDTO appResponseDTO = null;
        try {
            List<GrantEntity> grantEntityList = grantRepository.findByAltKey(altKey);
            appResponseDTO = new AppResponseDTO("200", null, "SUCCESS", grantEntityList.get(0));


        } catch (Exception e) {
            appResponseDTO = new AppResponseDTO("500", e.getMessage(), "FAILURE", null);
        }
        return appResponseDTO;
    }

    @Override

    public AppResponseDTO processGetAllRecord() {
        AppResponseDTO appResponseDTO = null;
        try {
            List<GrantEntity> grantEntityList = grantRepository.findAll();
            appResponseDTO = new AppResponseDTO("200", null, "SUCCESS", grantEntityList.get(0));

        } catch (Exception e) {
            appResponseDTO = new AppResponseDTO("500", e.getMessage(), "FAILURE", null);
        }
        return appResponseDTO;
    }

    @Override
    public AppResponseDTO processFindByPlanId(BigInteger planId) {
        AppResponseDTO appResponseDTO = null;
        try {
            List<GrantEntity> grantEntityList = grantRepository.getGrantsByPlanId(planId);
            appResponseDTO = new AppResponseDTO("200", null, "SUCCESS", grantEntityList.get(0));

        } catch (Exception e) {
            appResponseDTO = new AppResponseDTO("500", e.getMessage(), "FAILURE", null);
        }
        return appResponseDTO;
    }

    @Override
    public AppResponseDTO processGetGrantByPlanIdAndGrantStatusAndAllocationStatus(BigInteger planId, String grantStatus, String allocationStatus) {
        AppResponseDTO appResponseDTO = null;
        try {
            List<GrantEntity> grantEntityList = grantRepository.getGrantsByPlanId(planId);
            appResponseDTO = new AppResponseDTO("200", null, "SUCCESS", grantEntityList.get(0));

        } catch (Exception e) {
            appResponseDTO = new AppResponseDTO("500", e.getMessage(), "FAILURE", null);
        }
        return appResponseDTO;
    }

    @Override
    public AppResponseDTO processApproveGrantStatus(List<BigInteger> altKeyList) {

        AppResponseDTO appResponseDTO;

        try {
            grantRepository
                    .updateGrantStatusAndDate("Approved",new Date(),altKeyList);

            appResponseDTO = new AppResponseDTO("200", null, "SUCCESS",null);

        } catch (Exception e) {
            appResponseDTO = new AppResponseDTO(
                    "500",
                    e.getMessage(),
                    "FAILURE",
                    null
            );
        }

        return appResponseDTO;
    }

    @Override
    public AppResponseDTO processIsAcceptedAltKey(List<BigInteger> altKeyList) {
        AppResponseDTO appResponseDTO;

        try {
            grantRepository
                    .updateIsAcceptAndAcceotedDate("Yes", new Date(), altKeyList);

            appResponseDTO = new AppResponseDTO(
                    "200",
                    null,
                    "SUCCESS",
                    null
            );

        } catch (Exception e) {
            appResponseDTO = new AppResponseDTO(
                    "500",
                    e.getMessage(),
                    "FAILURE",
                    null
            );
        }

        return appResponseDTO;
    }

    @Override
    public AppResponseDTO processToGetEligibleGrantsByPlanId(BigInteger planId) {

        AppResponseDTO appResponseDTO;

        try {

            List<GrantEntity> grantList =
                    grantRepository.findEligibleGrants(planId);

            if (grantList == null || grantList.isEmpty()) {

                appResponseDTO = new AppResponseDTO(
                        "404",
                        "No eligible grants found",
                        "FAILURE",
                        null
                );

            } else {

                appResponseDTO = new AppResponseDTO(
                        "200",
                        null,
                        "SUCCESS",
                        grantList
                );
            }

        } catch (Exception e) {

            appResponseDTO = new AppResponseDTO(
                    "500",
                    e.getMessage(),
                    "FAILURE",
                    null
            );
        }

        return appResponseDTO;
    }
}

