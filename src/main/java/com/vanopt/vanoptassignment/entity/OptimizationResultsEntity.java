package com.vanopt.vanoptassignment.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.UUID;

@Data
@Entity
@Table(name ="optimization_results")
public class OptimizationResultsEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "request_id", nullable = false)
    private UUID requestId;

    @Column(name="name",nullable = false)
    private String name;

    @Column(name="volume",nullable = false)
    private int volume;

    @Column(name="revenue",nullable = false)
    private int revenue;
}