package com.sneha.pricingengine.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.sneha.pricingengine.entity.Component;
import com.sneha.pricingengine.repository.ComponentRepository;
import java.util.List;
import java.util.Optional;

@Service
public class ComponentService {

    @Autowired
    private ComponentRepository componentRepository;

    public Component saveComponent(Component component) {
        return componentRepository.save(component);
    }

    public List<Component> getAllComponents() {
        return componentRepository.findAll();
    }

    public Optional<Component> getComponentById(int id) {
        return componentRepository.findById(id);
    }

    public List<Component> getComponentsByCycleId(int cycleId) {
        return componentRepository.findByCycleCycleId(cycleId);
    }

    public void deleteComponent(int id) {
        componentRepository.deleteById(id);
    }

    public Component updateComponentPrice(int id, int newPrice) {
        Component component = componentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Component not found"));

        component.setComponentPrice(newPrice);

        return componentRepository.save(component);
    }

    public double calculateTax(int componentId) {

       Component component = componentRepository.findById(componentId)
            .orElseThrow(() -> new RuntimeException("Component not found"));

      double price = component.getComponentPrice();
      double tax = price * 18 / 100;
      double finalPrice = price + tax;
      return Math.round(finalPrice * 100.0) / 100.0;
    }

    public double calculateDiscountedPrice(int componentId, double discountPercentage) {

      Component component = componentRepository.findById(componentId)
            .orElseThrow(() -> new RuntimeException("Component not found"));

      if (discountPercentage < 0 || discountPercentage > 100) {
         throw new RuntimeException("Discount must be between 0 and 100");
        }

     double price = component.getComponentPrice();
     double discount = price * discountPercentage / 100;
     double discountedPrice = price - discount;
     double tax = discountedPrice * 18 / 100;
     double finalPrice = discountedPrice + tax;
     return Math.round(finalPrice * 100.0) / 100.0;
   }
}
