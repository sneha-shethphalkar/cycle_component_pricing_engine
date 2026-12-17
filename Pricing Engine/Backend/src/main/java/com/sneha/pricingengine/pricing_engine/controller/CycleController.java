package com.sneha.pricingengine.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.sneha.pricingengine.entity.Cycle;
import com.sneha.pricingengine.service.CycleService;
import org.springframework.security.access.prepost.PreAuthorize;
import java.util.List;

@RestController
@RequestMapping("/api/cycles")
public class CycleController {

    @Autowired
    private CycleService cycleService;

    @PreAuthorize("hasAuthority('SALES_TEAM')")
    @PostMapping
    public ResponseEntity<Cycle> addCycle(@RequestBody Cycle cycle) {
        return ResponseEntity.ok(cycleService.saveCycle(cycle));
    }

    @PreAuthorize("hasAnyAuthority('SALES_TEAM', 'SALESPERSON')")
    @GetMapping
    public ResponseEntity<List<Cycle>> getAllCycles() {
        return ResponseEntity.ok(cycleService.getAllCycles());
    }

    @PreAuthorize("hasAnyAuthority('SALES_TEAM', 'SALESPERSON')")
    @GetMapping("/{id}")
    public ResponseEntity<Cycle> getCycleById(@PathVariable Integer id) {
        return cycleService.getCycleById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PreAuthorize("hasAuthority('SALES_TEAM')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCycle(@PathVariable Integer id) {
        cycleService.deleteCycle(id);
        return ResponseEntity.ok("Cycle deleted successfully");
    }
}
