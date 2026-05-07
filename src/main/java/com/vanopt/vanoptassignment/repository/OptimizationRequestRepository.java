package com.vanopt.vanoptassignment.repository;
import com.vanopt.vanoptassignment.entity.OptimizationRequestEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface OptimizationRequestRepository extends JpaRepository<OptimizationRequestEntity, UUID> {
}
