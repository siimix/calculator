package com.service.calculator.services;

import com.service.calculator.controllers.MainController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class MainService {

    private static final Logger log = LoggerFactory.getLogger(MainService.class);

    public Double calculateFabrics(Double height, Double width) {
        log.info("Calculating Fabrics");
        return height * width;
    }
}
