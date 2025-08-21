package com.example.repository;

import org.springframework.stereotype.Repository;

import com.example.insurance.PolicyDTO;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Repository
public class InsuranceRepositoryImpl {
    private List<PolicyDTO> policies = new ArrayList<>(); // In-memory storage

    // Pre-populate with sample data from examples
    public InsuranceRepositoryImpl() {
        PolicyDTO p1 = new PolicyDTO();
        p1.setPolicyNumber("TL-309981");
        p1.setPolicyHolderName("Maria");
        p1.setDateOfBirth(LocalDate.parse("1994-06-21")); // Approximate for age 374 months ~31 years
        p1.setPolicyName("TermLife");
        p1.setPolicyType("Term Life Insurance");
        p1.setPremium(200.0);
        p1.setTenureInMonths(300);
        policies.add(p1);

        PolicyDTO p2 = new PolicyDTO();
        p2.setPolicyNumber("TL-552189");
        p2.setPolicyHolderName("Roger");
        p2.setDateOfBirth(LocalDate.parse("1980-12-21")); // Approximate for age 536 months ~44 years
        p2.setPolicyName("TermLifePlus");
        p2.setPolicyType("Term Life Insurance");
        p2.setPremium(300.0);
        p2.setTenureInMonths(100);
        policies.add(p2);

        PolicyDTO p3 = new PolicyDTO();
        p3.setPolicyNumber("TL-002319");
        p3.setPolicyHolderName("John M");
        p3.setDateOfBirth(LocalDate.parse("2012-12-21")); // Approximate for age 152 months ~12 years
        p3.setPolicyName("BasicTerm");
        p3.setPolicyType("Term Life Insurance");
        p3.setPremium(150.0);
        p3.setTenureInMonths(420);
        policies.add(p3);
    }

    public String buyPolicy(PolicyDTO policy) {
        policies.add(policy);
        return "The policy successfully added with policy number: " + policy.getPolicyNumber();
    }

    public List<PolicyDTO> getAllPolicyDetails() {
        return new ArrayList<>(policies);
    }
}