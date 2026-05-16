package org.pkp.service;

import org.springframework.stereotype.Service;

@Service
public class WelcomeService {
    public String Welcome(){


        return "Welcome ... Customer API is working..";
    }
}
