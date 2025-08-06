package com.service.calculator.controllers;

import com.service.calculator.services.MainService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("calculate/")
public class MainController {

    private static final Logger log = LoggerFactory.getLogger(MainController.class);
    private final MainService mainService;

    @Autowired
    public MainController(MainService mainService) {
        this.mainService = mainService;
    }

    @GetMapping("fabric/{width}/{height}")
    public ResponseEntity<Double> calculate(@PathVariable Double width, @PathVariable Double height) {

        return ResponseEntity.ok(mainService.calculateFabrics(height, width));
    }
}
