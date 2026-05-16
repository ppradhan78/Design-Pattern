package org.pkp.entity;


import jakarta.persistence.*;
import lombok.*;
import org.pkp.enums.RiskType;

@Entity
@Table(name = "risk_audit")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RiskAudit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;

    private Double transactionAmount;

    @Enumerated(EnumType.STRING)
    private RiskType riskType;

    private String riskResult;
}