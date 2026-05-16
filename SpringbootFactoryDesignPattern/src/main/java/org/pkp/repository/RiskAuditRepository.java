package org.pkp.repository;


import org.pkp.entity.RiskAudit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RiskAuditRepository
        extends JpaRepository<RiskAudit, Long> {
}