package com.sneha.pricingengine.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.sneha.pricingengine.entity.Component;
import java.util.List;

@Repository
public interface ComponentRepository extends JpaRepository<Component, Integer> {

    List<Component> findByCycleCycleId(Integer cycleId);
}
