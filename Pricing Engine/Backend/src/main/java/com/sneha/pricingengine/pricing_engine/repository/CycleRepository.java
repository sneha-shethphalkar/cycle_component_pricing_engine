package com.sneha.pricingengine.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.sneha.pricingengine.entity.Cycle;

@Repository
public interface CycleRepository extends JpaRepository<Cycle, Integer> {

}
