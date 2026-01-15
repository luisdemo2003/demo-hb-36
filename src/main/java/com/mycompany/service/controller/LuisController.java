package com.mycompany.service.controller;


import com.mycompany.service.model.Employee;
import com.mycompany.service.service.LuisService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class LuisController {
    @Autowired
    private LuisService luisService;

    @GetMapping("/")
    public String home() {
        return "Welcome to the Book API!";
    }


    @GetMapping("/criteria/{id}")
    public List<Employee> criteriaSearch(@PathVariable long id) {
        return luisService.criteriaSearch(id);
    }

    @GetMapping("/findall")
    public List<Employee> findAll() {
        return luisService.criteriaAll();
    }

    @GetMapping("/one_many")
    public String oneMany() {
        luisService.oneMany();
        return "One to Many";
    }

    @PostMapping ("/create")
    public String create(@RequestBody Employee employee) {
        luisService.createEmployee(employee);
        return "Employee created";
    }
}