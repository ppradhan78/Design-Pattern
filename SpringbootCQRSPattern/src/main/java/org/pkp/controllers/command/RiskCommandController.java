package org.pkp.controllers.command;

import lombok.RequiredArgsConstructor;
import org.pkp.command.dto.CreateRiskCommand;
import org.pkp.command.service.RiskCommandService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/risks")
@RequiredArgsConstructor
public class RiskCommandController {

    private final RiskCommandService service;

    @PostMapping
    public String createRisk(
            @RequestBody CreateRiskCommand command) {

        Long id = service.createRiskAssessment(command);

        return "Risk Assessment Created : " + id;
    }
}