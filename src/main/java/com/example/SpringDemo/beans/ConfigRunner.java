package com.example.SpringDemo.beans;

import com.example.SpringDemo.service.ApplyConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ConfigRunner implements CommandLineRunner {
    @Value("${folder.name}")
    String changeTicket;
    @Autowired
    ApplyConfigService applyConfigService;
    @Override
    public void run(String... args) throws Exception {
        /**/
        System.out.println("Running configurations from folder "+ changeTicket);
        applyConfigService.applyConfig();
        // Example: Perform some initialization or data loading
    }
}