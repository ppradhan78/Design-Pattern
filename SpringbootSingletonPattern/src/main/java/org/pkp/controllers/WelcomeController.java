package org.pkp.controllers;

import org.pkp.service.WelcomeService;
import org.pkp.util.LoggerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class WelcomeController {

    private final WelcomeService welcomeService;
    public WelcomeController(WelcomeService welcomeService){
        this.welcomeService=welcomeService;
    }
    @GetMapping("/welcome")
    public String Welcome(){
        LoggerService logger =
                LoggerService.getInstance();

        logger.log("WelcomeController");
        welcomeService.Welcome();
        return "Welcome ... Customer API is working..";
    }
}

