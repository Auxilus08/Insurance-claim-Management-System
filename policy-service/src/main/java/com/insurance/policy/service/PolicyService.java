package com.insurance.policy.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.insurance.policy.entity.Policy;
import com.insurance.policy.repository.PolicyRepository;

@Service
public class PolicyService {

    @Autowired
    private PolicyRepository repository;

    public Policy savePolicy(Policy policy) {
        return repository.save(policy);
    }

    public List<Policy> getPolicies() {
        return repository.findAll();
    }
}