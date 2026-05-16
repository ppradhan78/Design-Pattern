package org.pkp.controllers.query;


import lombok.RequiredArgsConstructor;
import org.pkp.query.dto.RiskDashboardResponse;
import org.pkp.query.service.RiskQueryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/risk-dashboard")
@RequiredArgsConstructor
public class RiskQueryController {

    private final RiskQueryService service;

    @GetMapping("/high-risk")
    public List<RiskDashboardResponse> getHighRiskCustomers() {

        return service.getHighRiskCustomers();
    }
}