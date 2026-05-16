package org.pkp.controllers;


import lombok.RequiredArgsConstructor;
import org.pkp.dto.request.RiskAssessmentRequest;
import org.pkp.dto.response.ApiResponse;
import org.pkp.dto.response.CustomerRiskProfileResponse;
import org.pkp.service.RiskAssessmentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/risk")
@RequiredArgsConstructor
public class RiskController {

    private final RiskAssessmentService service;

    @PostMapping("/assess")
    public ApiResponse<CustomerRiskProfileResponse>
    assessRisk(
            @RequestBody RiskAssessmentRequest request) {

        CustomerRiskProfileResponse response =
                service.assessRisk(
                        request.getCustomerId());

        return ApiResponse
                .<CustomerRiskProfileResponse>builder()
                .message("Risk assessment completed")
                .data(response)
                .build();
    }
}