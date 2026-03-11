package com.jsp.esop.entity;



import com.jsp.esop.dto.GrantDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigInteger;
import java.util.Date;


@Entity
@Data
@NoArgsConstructor
@Table(name="Grant_Entity")
public class GrantEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name ="alt_key")
    private Long altKey;
    @Column(name ="emp_id")
    private BigInteger empId;
    @Column(name ="grant_number")
    private Long grantNumber;
    @Column(name ="grant_price")
    private Double grantPrice;
    @Column(name = "grant_status")
    private String grantStatus="Pending";
    @Column(name ="allocation_status")
    private String allocationStatus="Pending";
    @Column(name ="is_accepted")
    private String isAccepted="No";
    @Column(name ="accepted_date")
    private Date acceptedDate;
    @Column(name ="frequancy")
    private Long frequency;
    @Column(name ="plan_id")
    private BigInteger planId;
    @Column(name ="created_date")
    private Date createdDate=new Date();
    @Column(name ="modified_date")
    private Date modifiedDate;



    public GrantEntity(GrantDTO grantDTO){
        this.grantPrice=grantDTO.getGrantPrice();
        this.grantNumber=grantDTO.getGrantNumber();
        this.frequency=grantDTO.getFrequency();
        this.planId=grantDTO.getPlanId();
        this.empId=grantDTO.getEmpId();
    }

}
