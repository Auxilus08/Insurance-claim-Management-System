package com.insurance.claim.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.insurance.claim.entity.Claim;
import com.insurance.claim.repository.ClaimRepository;

@Service
public class ClaimService {

    @Autowired
    private ClaimRepository repository;

    public Claim saveClaim(Claim claim) {
        return repository.save(claim);
    }

    public List<Claim> getClaims() {
        return repository.findAll();
    }
}