package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.exception.InsuranceException;
import com.example.insurance.PolicyDTO;
import com.example.insurance.PolicyReportDTO;
import com.example.repository.InsuranceRepositoryImpl;
import com.example.validator.Validator;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InsuranceServiceImpl {

    @Autowired
    private InsuranceRepositoryImpl insuranceRepository;

    public String buyPolicy(PolicyDTO policy) throws InsuranceException {
        try {
            Validator.validate(policy);
            return insuranceRepository.buyPolicy(policy);
        } catch (InsuranceException e) {
            System.err.println("Logged exception: " + e.getMessage());
            throw e;
        }
    }

    public double calculateAge(LocalDate dateOfBirth) {
        return (double) ChronoUnit.MONTHS.between(dateOfBirth, LocalDate.now());
    }

    public List<PolicyReportDTO> getReport(String policyType) throws InsuranceException {
        try {
            List<PolicyDTO> allPolicies = insuranceRepository.getAllPolicyDetails();
            List<PolicyDTO> filtered = allPolicies.stream()
                    .filter(p -> p.getPolicyType().equals(policyType))
                    .collect(Collectors.toList());
            if (filtered.isEmpty()) {
                throw new InsuranceException("Service.NO_RECORD");
            }
            List<PolicyReportDTO> reports = new ArrayList<>();
            for (PolicyDTO p : filtered) {
                PolicyReportDTO r = new PolicyReportDTO();
                r.setPolicyNumber(p.getPolicyNumber());
                r.setPolicyHolderName(p.getPolicyHolderName());
                r.setPolicyHolderAge(calculateAge(p.getDateOfBirth()));
                r.setTenureInMonths(p.getTenureInMonths());
                reports.add(r);
            }
            return reports;
        } catch (InsuranceException e) {
            System.err.println("Logged exception: " + e.getMessage());
            throw e;
        }
    }
}
