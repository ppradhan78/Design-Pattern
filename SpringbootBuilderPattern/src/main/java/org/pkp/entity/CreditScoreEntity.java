package org.pkp.entity;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CreditScoreEntity {

    private Integer creditScore;
    private String bureauStatus;
}