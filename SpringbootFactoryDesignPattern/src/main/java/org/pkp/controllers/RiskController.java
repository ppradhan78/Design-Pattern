package org.pkp.controllers;


import lombok.RequiredArgsConstructor;
import org.pkp.dto.RiskRequestDTO;
import org.pkp.service.RiskManagementService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/risk")
@RequiredArgsConstructor
public class RiskController {

    private final RiskManagementService service;

    @PostMapping("/evaluate")
    public String evaluateRisk(
            @RequestBody RiskRequestDTO request) {

        return service.processRisk(request);
    }
}