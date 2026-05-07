package com.vanopt.vanoptassignment.repository;
import com.vanopt.vanoptassignment.entity.OptimizationResultsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface OptimizationResultRepository extends JpaRepository<OptimizationResultsEntity, UUID>{
}
