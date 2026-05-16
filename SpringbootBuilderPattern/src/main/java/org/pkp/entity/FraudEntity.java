package org.pkp.entity;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class FraudEntity {

    private Boolean suspiciousActivity;
    private Integer fraudAlerts;
}