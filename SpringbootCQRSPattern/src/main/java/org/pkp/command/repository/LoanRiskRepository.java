package org.pkp.command.repository;


import org.pkp.entity.LoanRiskAssessment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRiskRepository
        extends JpaRepository<LoanRiskAssessment, Long> {
}