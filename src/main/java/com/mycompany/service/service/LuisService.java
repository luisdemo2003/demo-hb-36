package com.mycompany.service.service;
import com.mycompany.service.model.Employee;

import java.util.List;

public interface LuisService {
    void oneMany();
    List<Employee> criteriaSearch(long id);
    List<Employee> criteriaAll();
    void createEmployee( Employee employee);
}