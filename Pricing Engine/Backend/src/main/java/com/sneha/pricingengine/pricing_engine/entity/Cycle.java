package com.sneha.pricingengine.entity;

import jakarta.persistence.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "cycles")
public class Cycle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int cycleId;

    @Column(nullable = false)
    private String cycleName;

    private String companyName;

    @Column(nullable = false)
    private int cyclePrice;

    @JsonIgnore
    @OneToMany(mappedBy = "cycle", cascade = CascadeType.ALL)
    private List<Component> components;

    public Cycle() {
    }


    public int getCycleId() {
        return cycleId;
    }

    public void setCycleId(int cycleId) {
        this.cycleId = cycleId;
    }

    public String getCycleName() {
        return cycleName;
    }

    public void setCycleName(String cycleName) {
        this.cycleName = cycleName;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public int getCyclePrice() {
        return cyclePrice;
    }

    public void setCyclePrice(int cyclePrice) {
        this.cyclePrice = cyclePrice;
    }

    public List<Component> getComponents() {
        return components;
    }

    public void setComponents(List<Component> components) {
        this.components = components;
    }
}
