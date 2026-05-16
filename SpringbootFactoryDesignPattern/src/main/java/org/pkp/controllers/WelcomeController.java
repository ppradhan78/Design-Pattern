package org.pkp.controllers;

import org.pkp.service.RiskManagementService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class WelcomeController {


    public WelcomeController(RiskManagementService welcomeService){
    }
    @GetMapping("/welcome")
    public String Welcome(){


        return "Welcome ... Customer API is working..";
    }
}

