package com.umakant.backendsystemdesign.services;

public class EmailService {
    void sendInvoiceEmail(){
        var dbService = new MySqlDbService();
        var orderService = new OrderService(dbService);

    }
}
