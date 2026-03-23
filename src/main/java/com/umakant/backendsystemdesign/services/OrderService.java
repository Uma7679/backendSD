package com.umakant.backendsystemdesign.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final DBService dbService;

    public OrderService(DBService dbService) {
        this.dbService = dbService;
    }
}
