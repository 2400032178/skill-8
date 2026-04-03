package com.klu.model;

import jakarta.persistence.*;

@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String trainer;
    private double fee;

    public Course() {}

    public Course(Long id, String name, String trainer, double fee) {
        this.id = id;
        this.name = name;
        this.trainer = trainer;
        this.fee = fee;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getTrainer() { return trainer; }
    public void setTrainer(String trainer) { this.trainer = trainer; }

    public double getFee() { return fee; }
    public void setFee(double fee) { this.fee = fee; }
}