package com.umakant.backendsystemdesign.services;

public class DiscountService {
    double calculateDiscount(String type){
        if(type.equals("seasonal")){
            return 10.0;
        } else if (type.equals("clearance")) {
            return 20.0;
        }

        return 0.0;
    }
}
