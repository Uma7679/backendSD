package com.umakant.backendsystemdesign.services.distcount;


import org.springframework.stereotype.Service;

@Service
public class VipDiscount implements Discount {
    @Override
    public double calculate() {
        System.out.println("Calculating Vip Discount");
        return 0;
    }
}
