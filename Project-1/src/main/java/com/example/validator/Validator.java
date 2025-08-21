package com.example.validator;

import java.time.LocalDate;

import com.example.exception.InsuranceException;
import com.example.insurance.PolicyDTO;

public class Validator {
    public static final String INVALID_POLICY_NUMBER = "Policy number is invalid.";
    public static final String INVALID_HOLDER_NAME = "Policy holder name is invalid.";
    public static final String INVALID_DOB = "Date of birth is invalid.";
    public static final String INVALID_POLICY_NAME = "Policy name is invalid.";
    public static final String INVALID_POLICY_TYPE = "Policy type is invalid.";
    public static final String INVALID_PREMIUM = "Premium is invalid.";
    public static final String INVALID_TENURE = "Tenure is invalid.";

    public static void validate(PolicyDTO policy) throws InsuranceException {
        if (!validatePolicyNumber(policy.getPolicyNumber(), policy.getPolicyType())) {
            throw new InsuranceException(INVALID_POLICY_NUMBER);
        }
        if (!validatePolicyHolderName(policy.getPolicyHolderName())) {
            throw new InsuranceException(INVALID_HOLDER_NAME);
        }
        if (!validateDateOfBirth(policy.getDateOfBirth())) {
            throw new InsuranceException(INVALID_DOB);
        }
        if (!validatePolicyName(policy.getPolicyName())) {
            throw new InsuranceException(INVALID_POLICY_NAME);
        }
        if (!validatePolicyType(policy.getPolicyType())) {
            throw new InsuranceException(INVALID_POLICY_TYPE);
        }
        if (!validatePremium(policy.getPremium())) {
            throw new InsuranceException(INVALID_PREMIUM);
        }
        if (!validateTenure(policy.getTenureInMonths())) {
            throw new InsuranceException(INVALID_TENURE);
        }
    }

    public static boolean validatePolicyName(String policyName) {
        if (policyName == null || policyName.isEmpty()) return false;
        return policyName.matches("[a-zA-Z]+");
    }

    public static boolean validatePolicyType(String policyType) {
        if (policyType == null) return false;
        return policyType.equals("Term Life Insurance") || policyType.equals("Whole Life Policy") || policyType.equals("Endowment Plans");
    }

    public static boolean validatePremium(Double premium) {
        if (premium == null) return false;
        return premium > 100;
    }

    public static boolean validateTenure(Integer tenureInMonths) {
        if (tenureInMonths == null) return false;
        return tenureInMonths > 24;
    }

    public static boolean validateDateOfBirth(LocalDate dateOfBirth) {
        if (dateOfBirth == null) return false;
        return dateOfBirth.isBefore(LocalDate.now());
    }

    public static boolean validatePolicyNumber(String policyNumber, String policyType) {
        if (policyNumber == null || policyType == null) return false;
        String acronym;
        switch (policyType) {
            case "Term Life Insurance": acronym = "TL"; break;
            case "Whole Life Policy": acronym = "WL"; break;
            case "Endowment Plans": acronym = "EP"; break;
            default: return false;
        }
        String expectedFormat = acronym + "-\\d{6}";
        return policyNumber.matches(expectedFormat);
    }

    public static boolean validatePolicyHolderName(String policyHolderName) {
        if (policyHolderName == null || policyHolderName.isEmpty()) return false;
        policyHolderName = policyHolderName.trim();
        if (policyHolderName.isEmpty()) return false;
        String[] words = policyHolderName.split("\\s+");
        if (words.length == 0) return false;
        for (String word : words) {
            if (word.length() < 3 || !word.matches("[a-zA-Z]+")) return false;
        }
        return true;
    }
}
