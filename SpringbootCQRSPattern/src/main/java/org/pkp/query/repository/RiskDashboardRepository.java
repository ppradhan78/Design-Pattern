package org.pkp.query.repository;

import org.pkp.entity.LoanRiskAssessment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RiskDashboardRepository
        extends JpaRepository<LoanRiskAssessment, Long> {

    List<LoanRiskAssessment> findByRiskStatus(String riskStatus);
}