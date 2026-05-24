package com.insurance.claim.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.insurance.claim.entity.Claim;
import com.insurance.claim.service.ClaimService;

@RestController
@RequestMapping("/claims")
public class ClaimController {

    @Autowired
    private ClaimService service;

    @PostMapping
    public Claim addClaim(@RequestBody Claim claim) {
        return service.saveClaim(claim);
    }

    @GetMapping
    public List<Claim> getClaims() {
        return service.getClaims();
    }
}