package com.umakant.backendsystemdesign.services;

public class MySqlDbService implements DBService {
    @Override
    public void save() {
        System.out.println("saving data to MySql database...");
    }
}
