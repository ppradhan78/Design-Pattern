package org.pkp.service;

import org.pkp.util.LoggerService;
import org.springframework.stereotype.Service;

@Service
public class WelcomeService {
    public String Welcome(){
        LoggerService logger =
                LoggerService.getInstance();

        logger.log("WelcomeController");

        return "Welcome ... Customer API is working..";
    }
}
