package com.sneha.pricingengine.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sneha.pricingengine.entity.Cycle;
import com.sneha.pricingengine.repository.CycleRepository;
import java.util.List;
import java.util.Optional;

@Service
public class CycleService {

    @Autowired
    private CycleRepository cycleRepository;

    public Cycle saveCycle(Cycle cycle) {
        return cycleRepository.save(cycle);
    }

    public List<Cycle> getAllCycles() {
        return cycleRepository.findAll();
    }

    public Optional<Cycle> getCycleById(Integer id) {
        return cycleRepository.findById(id);
    }

    public void deleteCycle(Integer id) {
        cycleRepository.deleteById(id);
    }
}
