package com.vanopt.vanoptassignment.algorithm;
import com.vanopt.vanoptassignment.dto.AvailableShipmentDto;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;



class FindFinalShipmentsTest {
  private findFinalShipments backtrack;

  @BeforeEach
    void beforeEachTest(){
      backtrack=new findFinalShipments();

  }
  @Test
    void findsBestCombination(){
      List<AvailableShipmentDto> dtoList=new ArrayList<>();
      dtoList.add(new AvailableShipmentDto(5,120,"Parcel A"));
      dtoList.add(new AvailableShipmentDto(10,200,"Parcel B"));
      dtoList.add(new AvailableShipmentDto(3,80,"Parcel C"));
      dtoList.add(new AvailableShipmentDto(8,160,"Parcel D"));

      List<AvailableShipmentDto> finalResult=backtrack.finalShipments(dtoList,15);
      int totalRevenue=finalResult.stream().mapToInt(AvailableShipmentDto::getRevenue).sum();
      int totalVolume=finalResult.stream().mapToInt(AvailableShipmentDto::getVolume).sum();

      assertEquals(320,totalRevenue);
      assertTrue(totalVolume<=15);
  }
  @Test
    void dtoListEmpty(){
      List<AvailableShipmentDto> dtoList=new ArrayList<>();
      List<AvailableShipmentDto> finalResult=backtrack.finalShipments(dtoList,15);
      assertTrue(finalResult.isEmpty());
  }
  @Test
    void maxVolumeIsLessThanVolume(){
      List<AvailableShipmentDto> dtoList=new ArrayList<>();
      dtoList.add(new AvailableShipmentDto(10,100,"Parcel A"));
      List<AvailableShipmentDto> finalList=backtrack.finalShipments(dtoList,5);

      assertTrue(finalList.isEmpty());
  }

}