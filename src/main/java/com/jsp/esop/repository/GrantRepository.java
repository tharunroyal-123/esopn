package com.jsp.esop.repository;

import com.jsp.esop.entity.GrantEntity;
import org.hibernate.sql.Update;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;
@Repository
public interface GrantRepository extends JpaRepository<GrantEntity, BigInteger> {


    List<GrantEntity> findByAltKey(BigInteger altKey);



    @Query(value = "from GrantEntity where planId=:planId")
    List<GrantEntity> getGrantsByPlanId(BigInteger planId);


    @Query("from GrantEntity g where g.planId = :pId " +
            "and g.grantStatus = :gs " +
            "and g.allocationStatus = :as")
    List<GrantEntity> getGrantByPlanIdAndGrantStatusAndAllocationStatus(
            @Param("pId") BigInteger planId,
            @Param("gs") String grantStatus,
            @Param("as") String allocationStatus
    );

    @Modifying
    @Transactional
    @Query("UPDATE GrantEntity g SET g.grantStatus = :gs, g.modifiedDate = :md WHERE g.altKey IN :list")
    int updateGrantStatusAndDate(@Param("gs") String grantStatus,
                                 @Param("md") Date modifiedDate,
                                 @Param("list") List<BigInteger> ids);

    @Modifying
    @Transactional
    @Query("UPDATE GrantEntity g SET g.isAccepted = :isA, g.acceptedDate = :ad WHERE g.altKey IN :list")
    int  updateIsAcceptAndAcceotedDate(@Param("isA") String isAccepted,
                                 @Param("ad") Date acceptedDate,
                                 @Param("list") List<BigInteger> ids);

    @Query("SELECT g FROM GrantEntity g WHERE g.planId = :planId " +
            "AND g.grantStatus = 'Approved' " +
            "AND g.allocationStatus = 'Pending' " +
            "AND g.isAccepted = 'Yes'")
    List<GrantEntity> findEligibleGrants(@Param("planId") BigInteger planId);




}
