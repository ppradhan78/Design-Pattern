package org.pkp.controllers;

import org.pkp.service.RiskAggregationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class WelcomeController {

    private final RiskAggregationService welcomeService;
    public WelcomeController(RiskAggregationService welcomeService){
        this.welcomeService=welcomeService;
    }
    @GetMapping("/welcome")
    public String Welcome(){

        return "Welcome ... Customer API is working..";
    }
}

