package org.pkp.controllers;

import org.pkp.service.factory.RiskAssessmentFactory;
import org.pkp.dto.RiskRequest ;
import org.pkp.dto.RiskResponse ;
import org.pkp.service.template.RiskAssessmentTemplate ;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/risk")
@RequiredArgsConstructor
public class RiskController {

    private final RiskAssessmentFactory factory;

    @PostMapping("/assess")
    public RiskResponse assessRisk(
            @RequestBody RiskRequest request) {

        RiskAssessmentTemplate assessment =
                factory.getStrategy(
                        request.getRiskType());

        return assessment.assessRisk(request);
    }
}