package com.prueba.pruebaDes.service;


import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class Employees {

    @Cacheable(value = "employees", key = "#id")
    public String getEmployeesById(Long id) {
        //Aqui se encontraria el llamado al metodo encargado de lo relacionado a Carga y tratamiento de datos
        try { Thread.sleep(1500); } catch (InterruptedException ignored) {}
        return "Employee-" + id;
    }
}
