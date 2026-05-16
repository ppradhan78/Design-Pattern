package org.pkp.command.dto;


import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateRiskCommand {

    private Long customerId;

    private String customerName;

    private BigDecimal loanAmount;
}