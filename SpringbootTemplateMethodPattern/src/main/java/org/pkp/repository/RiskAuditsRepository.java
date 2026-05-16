package org.pkp.repository;


import org.pkp.entity.RiskAudits;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RiskAuditsRepository
        extends JpaRepository<RiskAudits, Long> {
}