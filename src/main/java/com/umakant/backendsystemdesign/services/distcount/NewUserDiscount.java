package com.umakant.backendsystemdesign.services.distcount;


import org.springframework.stereotype.Service;

@Service
public class NewUserDiscount implements Discount {

    @Override
    public double calculate() {
        System.out.println("Calculating new user Discount");
        return 5.0;
    }
}
