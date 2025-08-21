package com.example.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.exception.InsuranceException;
import com.example.insurance.PolicyDTO;
import com.example.insurance.PolicyReportDTO;
import com.example.service.InsuranceServiceImpl;

@RestController
@RequestMapping("/api")
public class InsuranceController {

    @Autowired
    private InsuranceServiceImpl insuranceService;

    @PostMapping("/buyPolicy")
    public ResponseEntity<String> buyPolicy(@RequestBody PolicyDTO policy) {
        try {
            String result = insuranceService.buyPolicy(policy);
            return ResponseEntity.ok(result);
        } catch (InsuranceException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/report/{policyType}")
    public ResponseEntity<?> getReport(@PathVariable String policyType) {
        try {
            List<PolicyReportDTO> reports = insuranceService.getReport(policyType);
            return ResponseEntity.ok(reports);
        } catch (InsuranceException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Insurance App is running!");
    }
}
