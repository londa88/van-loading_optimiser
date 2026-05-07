package com.vanopt.vanoptassignment.controller;
import com.vanopt.vanoptassignment.dto.OptimizationRequest;
import com.vanopt.vanoptassignment.dto.OptimizationResponse;
import com.vanopt.vanoptassignment.service.OptimizationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/optimize")
public class OptimizationController {
    private final OptimizationService optimizationService;

    @PostMapping
    public ResponseEntity<OptimizationResponse> optimize(@RequestBody OptimizationRequest optRequest){
        OptimizationResponse optResponse = optimizationService.optResponse(optRequest);
        return ResponseEntity.ok(optResponse);
    }
}
