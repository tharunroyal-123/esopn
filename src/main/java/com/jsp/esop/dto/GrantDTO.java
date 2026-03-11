package com.jsp.esop.dto;

import lombok.Data;

import java.math.BigInteger;

@Data
public class GrantDTO {

    private BigInteger empId;
    private Long grantNumber;
    private Double grantPrice;
    private Long frequency;
    private BigInteger planId;


}

