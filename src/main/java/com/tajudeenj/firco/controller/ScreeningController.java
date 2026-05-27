package com.tajudeenj.firco.controller;

import com.tajudeenj.firco.model.ScreeningRequest;
import com.tajudeenj.firco.model.ScreeningResult;
import com.tajudeenj.firco.service.SanctionsScreeningService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/screening")
public class ScreeningController {

    @Autowired
    private SanctionsScreeningService screeningService;

    @PostMapping("/name")
    public ResponseEntity<ScreeningResult> screenName(@RequestBody ScreeningRequest request) {
        return ResponseEntity.ok(screeningService.screenName(request));
    }

    @PostMapping("/transaction")
    public ResponseEntity<ScreeningResult> screenTransaction(@RequestBody ScreeningRequest request) {
        return ResponseEntity.ok(screeningService.screenTransaction(request));
    }

    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("FIRCO Screening Service is UP");
    }
}
