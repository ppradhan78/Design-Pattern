package org.pkp.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "risk_audits")
@Data
public class RiskAudits {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerId;
    private String riskType;
    private Double riskScore;
    private String decision;

    private LocalDateTime createdAt = LocalDateTime.now();
}