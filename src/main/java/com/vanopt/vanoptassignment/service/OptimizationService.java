package com.vanopt.vanoptassignment.service;
import com.vanopt.vanoptassignment.dto.AvailableShipmentDto;
import com.vanopt.vanoptassignment.dto.OptimizationRequest;
import com.vanopt.vanoptassignment.dto.OptimizationResponse;
import com.vanopt.vanoptassignment.entity.OptimizationResultsEntity;
import com.vanopt.vanoptassignment.entity.OptimizationRequestEntity;
import com.vanopt.vanoptassignment.algorithm.findFinalShipments;
import com.vanopt.vanoptassignment.repository.OptimizationRequestRepository;
import com.vanopt.vanoptassignment.repository.OptimizationResultRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OptimizationService {
  private final findFinalShipments findFinalList;
  private final OptimizationRequestRepository requestRepository;
  private final OptimizationResultRepository resultRepository;

  public OptimizationResponse optResponse(OptimizationRequest optRequest){
      if (optRequest.getMaxVolume() <= 0) {
          throw new IllegalArgumentException("maxVolume needs to be more than 0");
      }

      if (optRequest.getAvailableShipments() == null || optRequest.getAvailableShipments().isEmpty()) {
          throw new IllegalArgumentException("availableShipments cannot be empty");
      }

      for (AvailableShipmentDto shipment : optRequest.getAvailableShipments()) {
          if (shipment.getVolume() <= 0) {
              throw new IllegalArgumentException(
                       shipment.getName() + "-invalid volume: " + shipment.getVolume()
              );
          }
          if (shipment.getRevenue() <= 0) {
              throw new IllegalArgumentException(
                      shipment.getName() + "-invalid revenue: " + shipment.getRevenue()
              );
          }
      }
      List<AvailableShipmentDto> finalList=findFinalList.finalShipments(optRequest.getAvailableShipments(),
      optRequest.getMaxVolume());

      int totalVolume=finalList.stream().mapToInt(AvailableShipmentDto::getVolume).sum();
      int totalRevenue=finalList.stream().mapToInt(AvailableShipmentDto::getRevenue).sum();

      OptimizationRequestEntity requestEntity= new OptimizationRequestEntity();
      requestEntity.setMaxVolume(optRequest.getMaxVolume());
      requestEntity.setTotalRevenue(totalRevenue);
      requestEntity.setTotalVolume(totalVolume);
      requestEntity.setCreatedAt(Instant.now());
      OptimizationRequestEntity reqEntity=requestRepository.save(requestEntity);

      List<OptimizationResultsEntity> resultEntities = new ArrayList<>();

      for (AvailableShipmentDto shipment : finalList) {
          OptimizationResultsEntity entity = new OptimizationResultsEntity();
          entity.setRequestId(reqEntity.getId());
          entity.setName(shipment.getName());
          entity.setVolume(shipment.getVolume());
          entity.setRevenue(shipment.getRevenue());
          resultEntities.add(entity);
      }

      resultRepository.saveAll(resultEntities);

      OptimizationResponse result=new OptimizationResponse();
      result.setRequestId(reqEntity.getId());
      result.setSelectedShipments(finalList);
      result.setTotalRevenue(totalRevenue);
      result.setTotalVolume(totalVolume);
      result.setCreatedAt(reqEntity.getCreatedAt());

      return result;


  }
}
