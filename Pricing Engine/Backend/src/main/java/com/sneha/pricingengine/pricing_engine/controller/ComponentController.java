package com.sneha.pricingengine.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.sneha.pricingengine.entity.Component;
import com.sneha.pricingengine.service.ComponentService;
import org.springframework.security.access.prepost.PreAuthorize;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/components")
public class ComponentController {

    @Autowired
    private ComponentService componentService;
    
    @PreAuthorize("hasAuthority('SALES_TEAM')")
    @PostMapping
    public ResponseEntity<Component> addComponent(
            @RequestBody Component component) {

        return ResponseEntity.ok(
                componentService.saveComponent(component)
        );
    }

    @PreAuthorize("hasAnyAuthority('SALES_TEAM', 'SALESPERSON')")
    @GetMapping
    public ResponseEntity<List<Component>> getAllComponents() {
        return ResponseEntity.ok(
                componentService.getAllComponents()
        );
    }

    @PreAuthorize("hasAnyAuthority('SALES_TEAM', 'SALESPERSON')")
    @GetMapping("/{id}")
    public ResponseEntity<Component> getComponentById(
            @PathVariable int id) {

        Optional<Component> component =
                componentService.getComponentById(id);

        return component.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PreAuthorize("hasAnyAuthority('SALES_TEAM', 'SALESPERSON')")
    @GetMapping("/cycle/{cycleId}")
    public ResponseEntity<List<Component>> getComponentsByCycleId(
            @PathVariable int cycleId) {

        return ResponseEntity.ok(
                componentService.getComponentsByCycleId(cycleId)
        );
    }

    @PreAuthorize("hasAuthority('SALES_TEAM')")
    @PutMapping("/{id}/price")
    public ResponseEntity<Component> updateComponentPrice(
            @PathVariable int id,
            @RequestParam int newPrice) {

        return ResponseEntity.ok(
                componentService.updateComponentPrice(id, newPrice)
        );
    }

    @PreAuthorize("hasAuthority('SALES_TEAM')")
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteComponent(
            @PathVariable int id) {

        componentService.deleteComponent(id);

        return ResponseEntity.ok("Component deleted successfully");
    }

   @PreAuthorize("hasAnyAuthority('SALES_TEAM', 'SALESPERSON')")
   @GetMapping("/{id}/tax")
    public ResponseEntity<Double> calculateTax(@PathVariable int id) {
       return ResponseEntity.ok(componentService.calculateTax(id));
   }


  @PreAuthorize("hasAnyAuthority('SALES_TEAM', 'SALESPERSON')")
  @GetMapping("/{id}/discount")
    public ResponseEntity<Double> calculateDiscount( @PathVariable int id,
        @RequestParam double discountPercentage) {

    return ResponseEntity.ok(
            componentService.calculateDiscountedPrice(id, discountPercentage)
    );
}
}
