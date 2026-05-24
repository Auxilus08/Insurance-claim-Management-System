package com.insurance.policy.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.insurance.policy.entity.Policy;
import com.insurance.policy.service.PolicyService;

@RestController
@RequestMapping("/policies")
public class PolicyController {

    @Autowired
    private PolicyService service;

    @PostMapping
    public Policy addPolicy(@RequestBody Policy policy) {
        return service.savePolicy(policy);
    }

    @GetMapping
    public List<Policy> getPolicies() {
        return service.getPolicies();
    }
}