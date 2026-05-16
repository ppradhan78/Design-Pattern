package org.pkp.processor;


import org.pkp.dto.RiskRequestDTO;

public interface RiskProcessor {

    String evaluateRisk(RiskRequestDTO request);
}