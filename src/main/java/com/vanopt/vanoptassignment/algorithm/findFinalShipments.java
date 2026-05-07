package com.vanopt.vanoptassignment.algorithm;
import com.vanopt.vanoptassignment.dto.AvailableShipmentDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class findFinalShipments {
    private int mostRevenue;
    private List<AvailableShipmentDto> finalShipment;

    private void helper(int ind, int curVolume, int curRevenue,List<AvailableShipmentDto> curList,
                        List<AvailableShipmentDto> dtoList,int maxVolume){
        if(curVolume>maxVolume){
            return;
        }
        if(ind==dtoList.size()){
            if(curRevenue>mostRevenue){
                mostRevenue=curRevenue;
                finalShipment=new ArrayList<>(curList);
            }
            return;
        }
        AvailableShipmentDto curDto=dtoList.get(ind);
        helper(ind+1,curVolume,curRevenue,curList,dtoList,maxVolume);
        curList.add(curDto);
        helper(ind+1,curVolume+curDto.getVolume(),curRevenue+
                curDto.getRevenue(),curList,dtoList,maxVolume);
        curList.removeLast();
    }
    public List<AvailableShipmentDto> finalShipments (List<AvailableShipmentDto> dtoList, int maxVolume){
         mostRevenue=0;
         finalShipment=new ArrayList<>();
         helper(0,0,0,new ArrayList<>(),dtoList,maxVolume);
         return finalShipment;
    }
}
